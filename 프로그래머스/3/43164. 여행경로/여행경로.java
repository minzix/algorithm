import java.util.*;

class Solution {
    static String[][] tickets;
    static boolean[] visited;
    static String[] answer;

    public String[] solution(String[][] tickets) {
        this.tickets = tickets;              
        visited = new boolean[tickets.length];
        answer = new String[tickets.length + 1];

        // 출발지, 도착지 순으로 사전순 정렬
        Arrays.sort(tickets, (a, b) -> {
            if (a[0].equals(b[0])) return a[1].compareTo(b[1]);
            return a[0].compareTo(b[0]);
        });

        answer[0] = "ICN";
        dfs("ICN", 1);
        return answer;
    }

    private static boolean dfs(String cur, int idx) {
        if (idx == answer.length) return true;   // 항공권을 모두 사용함

        for (int i = 0; i < tickets.length; i++) {
            if (!visited[i] && tickets[i][0].equals(cur)) {
                visited[i] = true;
                answer[idx] = tickets[i][1];
                if (dfs(tickets[i][1], idx + 1)) return true;  // 처음 성공한 경로가 정답
                visited[i] = false;                            // 실패하면 표를 되돌림
            }
        }
        return false;
    }
}