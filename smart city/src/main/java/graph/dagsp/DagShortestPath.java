package graph.dagsp;

import model.Graph;
import graph.topo.TopoSort;
import java.util.*;


//  Shortest and longest path algorithms for DAGs.

public class DagShortestPath {
    private static int relaxations = 0;


      //Single-source shortest paths in a DAG.
    public static int[] shortestPaths(Graph graph, int src) {
        relaxations = 0;
        List<Integer> order = TopoSort.kahn(graph);

        if (order.isEmpty()) throw new IllegalArgumentException("Graph contains cycles");

        int[] dist = new int[graph.n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int u : order) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (Graph.Edge e : graph.adj[u]) {
                    if (dist[e.to] > dist[u] + e.weight) {
                        dist[e.to] = dist[u] + e.weight;
                        relaxations++;
                    }
                }
            }
        }

        return dist;
    }


      //Single-source longest paths in a DAG (critical path).

    public static int[] longestPaths(Graph graph, int src) {
        relaxations = 0;
        List<Integer> order = TopoSort.kahn(graph);

        if (order.isEmpty()) {
            throw new IllegalArgumentException("Graph contains cycles");
        }

        int[] dist = new int[graph.n];
        Arrays.fill(dist, Integer.MIN_VALUE);
        dist[src] = 0;

        for (int u : order) {
            if (dist[u] != Integer.MIN_VALUE) {
                for (Graph.Edge e : graph.adj[u]) {
                    if (dist[e.to] < dist[u] + e.weight) {
                        dist[e.to] = dist[u] + e.weight;
                        relaxations++;
                    }
                }
            }
        }

        return dist;
    }

    public static int getRelaxations() {
        return relaxations;
    }

    /**
     * Reconstruct path from source to destination.
     */
    public static List<Integer> reconstructPath(Graph graph, int src, int dest, int[] dist) {
        if (dist[dest] == Integer.MAX_VALUE || dist[dest] == Integer.MIN_VALUE) {
            return new ArrayList<>(); // No path exists
        }

        List<Integer> path = new ArrayList<>();
        path.add(dest);
        int current = dest;

        while (current != src) {
            boolean found = false;
            for (int u = 0; u < graph.n; u++) {
                for (Graph.Edge e : graph.adj[u]) {
                    if (e.to == current && dist[u] + e.weight == dist[current]) {
                        path.add(0, u);
                        current = u;
                        found = true;
                        break;
                    }
                }
                if (found) break;
            }
            if (!found) break;
        }

        return path;
    }
}
