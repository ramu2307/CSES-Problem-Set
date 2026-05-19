import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class ArrayDescription {

    static int n;
    static int m;

    static int[] arr;

    static final int MOD = 1_000_000_007;

    static int[][] dp;

    public static void main(String[] args) throws IOException {
        
        FastScanner fs = new FastScanner(System.in);

        n = fs.nextInt();
        m = fs.nextInt();

        arr = new int[n];
        dp = new int[n + 1][m + 1];
        for(int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], -1);
        }
        for(int i = 0; i < n; i++) {
            arr[i] = fs.nextInt();
        }

        int ans = 0;

        if(arr[0] != 0) {
            ans = solve(1, arr[0]);
        }
        else {
            for(int val = 1; val <= m; val++) {
                ans = (ans + solve(1, val) % MOD) % MOD;
            }
        }

        System.out.println(ans);

    }

    public static int solve(int i, int prev) {


        if(i == n) return 1;

        if(dp[i][prev] != -1) return dp[i][prev];

        int ways = 0;

        if(arr[i] != 0) {
            int val = arr[i];
            if(Math.abs(val - prev) <= 1) {
                ways = solve(i + 1, arr[i]) % MOD;
            }
        }

        else {
            int start = Math.max(1, prev - 1);
            int end = Math.min(m, prev + 1);

            for(int val = start; val <= end; val++) {
                ways = (ways + solve(i + 1, val) % MOD) % MOD;
            }
        }

        return dp[i][prev] = ways;

    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream is) {
            in = is;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;

                if (len <= 0) return -1;
            }

            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ');

            long sign = 1;

            if (c == '-') {
                sign = -1;
                c = read();
            }

            long val = 0;

            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }

            return val * sign;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }
}