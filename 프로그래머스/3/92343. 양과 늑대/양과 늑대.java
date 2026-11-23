import java.util.*;

// 일반적인 dfs는 현재 노드의 자식으로만 이동해서, 다른 가지로 넘어갔다가 돌아오는 경우를 따지지 못함
// 따라서 지금까지 방문한 모든 노드의 자식 중 아직 방문하지 않은 노드를 다음 후보로 탐색하고 백트래킹하는 것이 포인트

class Solution {
    static List<List<Integer>> graph;
    static int answer;
    static int[] info;
    static boolean[] visited;

    public int solution(int[] info, int[][] edges) {
        this.info = info;
        answer = 0;
        int n = info.length;
        
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }

        visited = new boolean[n];
        visited[0] = true;
        dfs(1, 0);

        return answer;
    }

    private static void dfs(int sheep, int wolf) {
        answer = Math.max(answer, sheep);

        for (int cur = 0; cur < info.length; cur++) {
            if (visited[cur]) { // 방문한 노드들에 연결된 next 노드들을 찾기!!
                for (int next : graph.get(cur)) {
                    if (!visited[next]) { 
                        int nextSheep = sheep;
                        int nextWolf = wolf;

                        if (info[next] == 0) nextSheep++;
                        else nextWolf++;

                        // 늑대가 양과 같거나 많아지면 잡아먹히므로 건너뜀
                        // 이후 양의 수가 더 늘어난 상태에서 같은 노드를 재방문 시 후보가 될 수 있음 
                        if (nextWolf < nextSheep) { 
                            visited[next] = true;
                            dfs(nextSheep, nextWolf);
                            visited[next] = false;
                        }
                    }
                }
            }
        }
    }
}