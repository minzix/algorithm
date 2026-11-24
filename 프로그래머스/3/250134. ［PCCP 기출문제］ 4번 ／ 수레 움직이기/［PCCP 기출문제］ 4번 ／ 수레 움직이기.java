import java.util.*;

class Point {
    int x;
    int y;
    Point (int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Solution {
    static boolean[][] visitedA, visitedB;
    static int answer, n, m;
    static int[][] maze;
    static Point endA, endB;
    static int[] dx = {0, 0, 1, -1};
    static int[] dy = {1, -1, 0, 0};
    
    public int solution(int[][] maze) {
        answer = Integer.MAX_VALUE;
        this.maze = maze;
        
        n = maze.length;
        m = maze[0].length;
        
        visitedA = new boolean[n][m];
        visitedB = new boolean[n][m];
        
        Point startA = new Point(0, 0);
        Point startB = new Point(0, 0);
        endA = new Point(0, 0);
        endB = new Point(0, 0);
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (maze[i][j] == 1) {
                    startA.x = j;
                    startA.y = i;
                }
                else if (maze[i][j] == 2) {
                    startB.x = j;
                    startB.y = i;
                }
                else if (maze[i][j] == 3) {
                    endA.x = j;
                    endA.y = i;
                } 
                else if (maze[i][j] == 4) {
                    endB.x = j;
                    endB.y = i;
                }
            }
        }
        
        visitedA[startA.y][startA.x] = true;
        visitedB[startB.y][startB.x] = true;
        
        dfs(startA, startB, 0);
        if (answer == Integer.MAX_VALUE) return 0;
        else return answer;
    }
    
    private static void dfs (Point A, Point B, int count) {
        boolean isA = (A.x == endA.x && A.y == endA.y);
        boolean isB = (B.x == endB.x && B.y == endB.y);
         
        if (isA && isB) {
            answer = Math.min(answer, count);
            return;
        }
        
        // A가 도착한 경우: A는 고정하고 B만 움직인다.
        if (isA) {
            for (int j = 0; j < 4; j++) {
                int nbx = B.x + dx[j];
                int nby = B.y + dy[j];
                
                if (!isRange(nbx, nby)) continue;
                if (nbx == A.x && nby == A.y) continue;
                
                if (!visitedB[nby][nbx] && maze[nby][nbx] != 5) {
                    visitedB[nby][nbx] = true;
                    dfs(A, new Point(nbx, nby), count + 1);
                    visitedB[nby][nbx] = false;
                }
            }
            return;
        }
        
        // B가 도착한 경우: B는 고정하고 A만 움직인다.
        if (isB) {
            for (int i = 0; i < 4; i++) {
                int nax = A.x + dx[i];
                int nay = A.y + dy[i];
                
                if (!isRange(nax, nay)) continue;
                // 충돌 검사는 B의 실제 위치와 비교
                if (nax == B.x && nay == B.y) continue;
                
                if (!visitedA[nay][nax] && maze[nay][nax] != 5) {
                    visitedA[nay][nax] = true;
                    dfs(new Point(nax, nay), B, count + 1);
                    visitedA[nay][nax] = false;
                }
            }
            return;
        }
        
        // 둘 다 도착하지 않은 경우: A, B 둘 다 이동
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int nax = A.x + dx[i];
                int nay = A.y + dy[i];
                int nbx = B.x + dx[j];
                int nby = B.y + dy[j];
                
                // 같은 칸으로 이동 금지
                if (nax == nbx && nay == nby) continue; 
                // 자리 바꾸기 금지
                if (nax == B.x && nay == B.y && nbx == A.x && nby == A.y) continue;
                
                if (isRange(nax, nay) && isRange(nbx, nby)) { 
                    if (!visitedA[nay][nax] && !visitedB[nby][nbx] && maze[nay][nax] != 5 && maze[nby][nbx] != 5) {
                        visitedA[nay][nax] = true;
                        visitedB[nby][nbx] = true;

                        dfs(new Point (nax, nay), new Point (nbx, nby), count + 1);

                        visitedA[nay][nax] = false;
                        visitedB[nby][nbx] = false; 
                    }
                }
            }
        }
    }
    
    private static boolean isRange (int x, int y) {
        return 0 <= x && 0 <= y && x < m && y < n;
    }
}