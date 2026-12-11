import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        Map<String, Integer> map = new HashMap<>();
        
        for (String p : participant) {
            map.put(p, map.getOrDefault(p, 0) + 1);
        }
        
        for (String c : completion) {
            map.put(c, map.get(c) - 1);    
        }
        
        // map 순회하면서 값이 0이 아닌 애 반환
        for (String k : map.keySet()) {
            if (map.get(k) != 0) answer = k;
        }
        
        return answer;
    }
}