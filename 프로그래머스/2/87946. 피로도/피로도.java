import java.util.*;

class Solution {
    static int n, k, answer;
    static boolean[] visited;
    static int[][] dungeons;
    
    public int solution(int k, int[][] dungeons) {
        answer = 0;
        n = dungeons.length;
        visited = new boolean[n];
        
        this.k = k;
        this.dungeons = dungeons;
        
        dfs(k, 0);
        
        return answer;
    }
    
    private static void dfs (int currentK, int idx) {
        answer = Math.max(idx, answer);
        
        if (idx == n) return;
        
        for (int i = 0; i < n; i++) {
            int requiredK = dungeons[i][0];
            int consumeK = dungeons[i][1];
            
            if (currentK >= requiredK && !visited[i]) {
                visited[i] = true;
                dfs(currentK - consumeK, idx + 1);
                visited[i] = false;
            }
        }
    }
}