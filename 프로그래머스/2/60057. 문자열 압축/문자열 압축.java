import java.util.*;

class Solution {
    public int solution(String s) {
        int len = s.length();
        int sub = 1;                                  
        int answer = len;                             
        StringBuilder sb = new StringBuilder();
        
        while (sub <= len / 2) {
            String tmp = "";
            int count = 0;
            for (int i = 0; i + sub <= len; i += sub) {           
                if (tmp.equals(s.substring(i, i + sub))) {        
                    count++;
                }
                else {
                    if (count > 1) sb.append(count);              
                    sb.append(tmp);
                    tmp = s.substring(i, i + sub);                
                    count = 1;                                   
                }
            }
            if (count > 1) sb.append(count);                     
            sb.append(tmp);    
            
            if (len % sub != 0) sb.append(s.substring(len - len % sub));  
            
            answer = Math.min(answer, sb.length());
            sb.setLength(0);
            sub++;                                               
        }
        return answer;
    }
}