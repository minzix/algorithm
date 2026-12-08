import java.util.*;
import java.io.*;

class Point {
    int x;
    int y;
    int b;
    
    Point (int x, int y, int b) {
        this.x = x;
        this.y = y;
        this.b = b;
    }
}

// 시작점 (1, 1) -> 도착점 (N, M)
// 최단경로: bfs + 3차원 visited (제일 오른쪽 차원은 부순 벽의 개수 기록)
public class Main {
    static char[][] maze;
    static int[] dx = {0, 0, 1, -1};
    static int[] dy = {1, -1, 0, 0};
    static int N, M;
    static boolean[][][] visited;
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        maze = new char[N][M];
        visited = new boolean[N][M][2];

        for (int i = 0; i < N; i++) {
            int j = 0;
            String str = br.readLine();
            for (char c : str.toCharArray()) {
                maze[i][j] = c;
                j++;
            }
        }

        System.out.println(bfs(new Point(0, 0, 0)));
    }

    private static int bfs (Point start) {
        Queue<Point> queue = new LinkedList<>();
        queue.add(start);
        visited[0][0][0] = true;
        int count = 1;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size > 0) {
                Point p = queue.poll();
                if (p.x == M - 1 && p.y == N - 1) {
                    return count;
                }
                for (int i = 0; i < 4; i++) {
                    int nx = p.x + dx[i];
                    int ny = p.y + dy[i];
    
                    if (isRange(nx, ny) && !visited[ny][nx][p.b]) {
                        if (maze[ny][nx] == '0') { 
                            visited[ny][nx][p.b] = true;
                            queue.add(new Point(nx, ny, p.b));
                        } else if (maze[ny][nx] == '1' && p.b  == 0 && !visited[ny][nx][1]) {
                            visited[ny][nx][1] = true;
                            queue.add(new Point(nx, ny, 1));
                        }
                    }
                }
                size--;
            }
            count++;
        }
        return -1;
    }

    private static boolean isRange (int x, int y) {
        return 0 <= x && 0 <= y && x < M && y < N;
    }
}