package Module16;

import java.util.*;

public class GraphBasic {

    int V;
    List<List<Integer>> adj;

    GraphBasic(int V) {
        this.V = V;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u); // undirected
    }

    void BFS(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }

    void DFS(int start, boolean[] visited) {
        visited[start] = true;
        System.out.print(start + " ");

        for (int neighbor : adj.get(start)) {
            if (!visited[neighbor])
                DFS(neighbor, visited);
        }
    }

    public static void main(String[] args) {
        GraphBasic g = new GraphBasic(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);

        System.out.print("BFS: ");
        g.BFS(0);

        System.out.print("\nDFS: ");
        g.DFS(0, new boolean[5]);
    }
}
