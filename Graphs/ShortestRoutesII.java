import java.io.IOException;
import java.io.InputStream;

public class ShortestRoutesII {
    
    static long INF = (long)1e18;
    public static void main(String[] args) throws IOException {
        
        FastScanner fs = new FastScanner(System.in);

        int n = fs.nextInt();
        int m = fs.nextInt();
        int queries = fs.nextInt();

        long[][] len = new long[n + 1][n + 1];
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                len[i][j] = INF;
            }

            len[i][i] = 0L;
        }

        for(int e = 0; e < m; e++) {
            int s = fs.nextInt();
            int d = fs.nextInt();
            long length = fs.nextLong();
            if(len[s][d] > length) {
                len[s][d] = length;
            }
            if(len[d][s] > length) {
                len[d][s] = length;
            }
        }

        for(int k = 1; k <= n; k++) {
            for(int i = 1; i <= n;i++) {
                for(int j = 1; j <= n; j++) {
                    if(len[i][k] < INF && len[k][j] < INF) {
                        len[i][j] = Math.min(len[i][j], len[i][k] + len[k][j]);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int q = 0; q < queries; q++) {
            int s = fs.nextInt();
            int d = fs.nextInt();

            if(len[s][d] < INF) {
                sb.append(len[s][d]).append("\n");
            }
            else {
                sb.append("-1").append("\n");
            }
        }

        System.out.println(sb.toString());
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