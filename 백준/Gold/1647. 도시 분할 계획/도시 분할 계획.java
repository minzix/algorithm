import java.util.*;
import java.io.*;

// union and find 로 연결하고 마지막에 유지비 젤 비싼 간선 하나 더 빼서 마을 두 개로 분리하기

class Edge {
    int n1;
    int n2;
    int w;

    Edge (int n1, int n2, int w) {
        this.n1 = n1;
        this.n2 = n2;
        this.w = w;
    }
}

public class Main {
    static int[] parent;
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        parent = new int[N];
        for (int i = 0; i < N; i++) parent[i] = i;

        PriorityQueue<Edge> pq = new PriorityQueue<>((a, b) -> a.w - b.w);
        
        for (int i = 0; i < M; i++) {
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(st2.nextToken()) - 1;
            int B = Integer.parseInt(st2.nextToken()) - 1;
            int C = Integer.parseInt(st2.nextToken());
            pq.add(new Edge(A, B, C));
        }

        int answer = 0;
        int max = 0;
        
        while (!pq.isEmpty()) {
            Edge e = pq.poll();
            if (find(e.n1) != find(e.n2)) {
                union(e.n1, e.n2);
                answer += e.w;
                max = Math.max(max, e.w);
            } 
        }

        System.out.println(answer - max);
    }

    private static int find (int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    private static void union (int a, int b) {
        a = find(a);
        b = find(b);
        if (a != b) parent[a] = b;
    }
}