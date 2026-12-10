import java.util.*;

class Solution {
    static int[] parent;
    public int solution(int n, int[][] computers) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (computers[i][j] == 1) {
                    union(i, j);
                }
            }
        }
        
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) set.add(find(i));
        return set.size();
    }
    
    private static int find (int x) {
        if (x == parent[x]) return x;
        return parent[x] = find(parent[x]);
    }
    
    private static void union (int a, int b) {
        a = find(a);
        b = find(b);
        
        if (a != b) parent[a] = b;
    }
}