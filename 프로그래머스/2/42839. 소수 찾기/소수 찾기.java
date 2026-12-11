import java.util.*;

class Solution {
    static Set<Integer> set;
    static boolean[] visited;
    static String numbers;
    
    public int solution(String numbers) {
        int answer = 0;
        set = new HashSet<>();
        visited = new boolean[numbers.length()];
        this.numbers = numbers;
        
        dfs(new StringBuilder(), 0);
        
        for (Integer num : set) {
            if (isPrime(num)) answer++;
        }
        
        return answer;
    }
    
    // 순열 
    private static void dfs (StringBuilder sb, int count) {
        if (sb.length() != 0) set.add(Integer.parseInt(sb.toString()));
        if (count == numbers.length()) return;
        
        for (int i = 0; i < numbers.length(); i++) {
            if (!visited[i]) {
                visited[i] = true;
                sb.append(numbers.charAt(i));
                dfs(sb, count + 1);
                sb.deleteCharAt(sb.length() - 1);   // 붙인 글자 되돌리기
                visited[i] = false;
            }
        }
    }
    
    private static boolean isPrime (int n) {
        if (n == 1 || n == 0) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}