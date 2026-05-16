import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class ShortestRoutesI {

    static int n;
    static int m;

    public static void main(String[] args) throws IOException{
        FastScanner fs = new FastScanner(System.in);
        
        n = fs.nextInt();
        m = fs.nextInt();

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int j = 0; j < m; j++) {
            int a = fs.nextInt();
            int b = fs.nextInt();
            int c = fs.nextInt();

            graph.get(a).add(new int[]{b, c});

        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[]{1, 0});
        dist[1] = 0;

        while(!pq.isEmpty()) {
            long[] current = pq.poll();

            int node = (int)current[0];
            long d = current[1];

            if(d > dist[node]) continue;

            for(int[] neighbour : graph.get(node)) {
                int neighNode = neighbour[0];
                int weight = neighbour[1];

                if(dist[neighNode] > d + weight) {
                    dist[neighNode] = d + weight;
                    pq.add(new long[]{neighNode, dist[neighNode]});
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            sb.append(dist[i]).append(' ');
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