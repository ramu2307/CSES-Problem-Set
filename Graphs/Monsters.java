import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;

public class Monsters {

    static int n;
    static int m;
    
    static char[][] grid;
    static int[][] monsterTime;

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static char[] moveChar = {'U', 'D', 'L', 'R'};

    static int[][] playerTime;
    static char[][] playerMove;

    static boolean isValid(int r, int c) {
        return r >= 0 && r < n && c >= 0 && c < m;
    }

    static boolean isBoundary(int r, int c) {
        return r == 0 || r == n - 1 || c == 0 || c == m - 1;
    }

    public static void main(String[] args) throws Exception {
        
        FastScanner fs = new FastScanner(System.in);
        n = fs.nextInt();
        m = fs.nextInt();

        grid = new char[n][m];
        monsterTime = new int[n][m];
        playerTime = new int[n][m];
        playerMove = new char[n][m];
        for(int i = 0; i < n; i++) {
            Arrays.fill(monsterTime[i], Integer.MAX_VALUE);
            Arrays.fill(playerTime[i], -1);
        }
        ArrayDeque<int[]> monsterQueue = new ArrayDeque<>();

        int startX = -1;
        int startY = -1;

        for(int i = 0; i < n; i++) {
            String row = fs.next();

            for(int j = 0; j < m; j++) {
                grid[i][j] = row.charAt(j);

                if(grid[i][j] == 'M') {
                    monsterTime[i][j] = 0;
                    monsterQueue.add(new int[]{i, j});
                }

                if(grid[i][j] == 'A') {
                    startX = i;
                    startY = j;
                }

            }
        }

        if(isBoundary(startX, startY)) {
            System.out.println("YES");
            System.out.print("0");
            System.out.println();
            return;
        }

        while (!monsterQueue.isEmpty()) {
            
            int[] current = monsterQueue.poll();

            int r = current[0];
            int c = current[1];

            for(int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if(!isValid(nr, nc)) continue;

                if(grid[nr][nc] == '#') continue;

                if(monsterTime[nr][nc] > monsterTime[r][c] + 1) {
                    monsterTime[nr][nc] = monsterTime[r][c] + 1;
                    monsterQueue.add(new int[]{nr, nc});
                }
            }

        }

        ArrayDeque<int[]> playerQueue = new ArrayDeque<>();
        playerTime[startX][startY] = 0;
        playerQueue.add(new int[]{startX, startY});

        while(!playerQueue.isEmpty()) {
            int current[] = playerQueue.poll();
            

            int r = current[0];
            int c = current[1];

            if(isBoundary(r, c)) {
                StringBuilder sb = new StringBuilder();

                while(!(r == startX && c == startY)) {
                    char move = playerMove[r][c];
                    sb.append(move);
                    
                    if(move == 'L') {
                        c++;
                    }
                    else if(move == 'R') {
                        c--;
                    }
                    else if(move == 'U') {
                        r++;
                    }
                    else {
                        r--;
                    }
                }

                sb.reverse();
                System.out.println("YES");
                System.out.println(sb.length());
                System.out.println(sb.toString());
                return;
            }

            for(int k = 0; k < 4; k++) {
                
                int nr = r + dr[k];
                int nc = c + dc[k];

                if(!isValid(nr, nc)) continue;

                if(grid[nr][nc] == '#') continue;

                if(playerTime[nr][nc] != -1) continue;
                
                if(playerTime[r][c] + 1 < monsterTime[nr][nc]) {
                    playerTime[nr][nc] = playerTime[r][c] + 1;
                    playerMove[nr][nc] = moveChar[k];
                    playerQueue.add(new int[]{nr, nc});
                }
            }
        }

        System.out.println("NO");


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

                if (len <= 0) {
                    return -1;
                }
            }

            return buffer[ptr++];
        }

        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c;

            do {
                c = read();
            } while (c <= ' ');

            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }

            return sb.toString();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}