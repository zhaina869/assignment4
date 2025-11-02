package graph.topo;

import model.Graph;
import java.util.*;


  //Topological sorting using Kahn's algorithm.

public class TopoSort {
    private static int operations = 0;


     // Kahn's algorithm for topological sorting.
     //Returns empty list if graph has cycles.

    public static List<Integer> kahn(Graph graph) {
        operations = 0;
        int[] indegree = new int[graph.n];

        // Calculate in-degrees
        for (int u = 0; u < graph.n; u++) {
            for (Graph.Edge e : graph.adj[u]) {
                indegree[e.to]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < graph.n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
                operations++; // push operation
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            operations++; // pop operation
            order.add(u);

            for (Graph.Edge e : graph.adj[u]) {
                indegree[e.to]--;
                if (indegree[e.to] == 0) {
                    queue.add(e.to);
                    operations++; // push operation
                }
            }
        }

        // If not all vertices are processed, graph has cycle
        if (order.size() != graph.n) {
            return new ArrayList<>(); // Return empty list for cyclic graph
        }

        return order;
    }

    public static int getOperations() {
        return operations;
    }
}
