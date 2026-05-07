package q14;

import java.util.*;

public class Graph {
  public static void main(String[] args) {
    int v = 5;
    // Adjacency Matrix
    int[][] matrix = new int[v][v];
    matrix[0][1] = 1;
    matrix[1][0] = 1; // Edge between 0 and 1

    // Adjacency List
    ArrayList<ArrayList<Integer>> adj = new ArrayList<>(v);
    for (int i = 0; i < v; i++)
      adj.add(new ArrayList<>());
    adj.get(0).add(1);
    adj.get(1).add(0);

    System.out.println("Graph representation initialized (Matrix and List).");
  }
}
