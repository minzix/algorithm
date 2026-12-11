import java.util.*;

class Solution {
    static int[] numbers;
    static int target, answer;
    
    public int solution(int[] numbers, int target) {
        answer = 0;
        this.target = target;
        this.numbers = numbers;
        
        dfs(0, 0);
        
        return answer;
    }
    
    private static void dfs (int number, int idx) {
        if (idx == numbers.length) {
            if (number == target) answer++;
            return;
        }
        
        dfs(number + numbers[idx], idx + 1);
        dfs(number - numbers[idx], idx + 1);
    }
}