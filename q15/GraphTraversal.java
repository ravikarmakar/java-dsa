package q15;

import java.util.*;

public class GraphTraversal {
  static void bfs(int start, ArrayList<ArrayList<Integer>> adj, int v) {
    boolean[] visited = new boolean[v];
    Queue<Integer> q = new LinkedList<>();
    visited[start] = true;
    q.add(start);
    while (!q.isEmpty()) {
      int node = q.poll();
      System.out.print(node + " ");
      for (int it : adj.get(node)) {
        if (!visited[it]) {
          visited[it] = true;
          q.add(it);
        }
      }
    }
  }

  static void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
    visited[node] = true;
    System.out.print(node + " ");
    for (int it : adj.get(node)) {
      if (!visited[it])
        dfs(it, visited, adj);
    }
  }

  public static void main(String[] args) {
    int v = 5;
    ArrayList<ArrayList<Integer>> adj = new ArrayList<>(v);
    for (int i = 0; i < v; i++)
      adj.add(new ArrayList<>());
    adj.get(0).add(1);
    adj.get(0).add(2);
    adj.get(1).add(3);
    adj.get(2).add(4);

    System.out.print("BFS: ");
    bfs(0, adj, v);
    System.out.print("\nDFS: ");
    dfs(0, new boolean[v], adj);
  }
}
