import model.Graph;
import graph.scc.TarjanSCC;
import graph.topo.TopoSort;
import graph.dagsp.DagShortestPath;
import util.GraphLoader;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] datasets = {
                "data/small1.json",
                "data/small2.json",
                "data/small3.json",
                "data/medium1.json",
                "data/medium2.json",
                "data/medium3.json",
                "data/large1.json",
                "data/large2.json",
                "data/large3.json"
        };

        System.out.println("=== Smart City - Testing All Datasets ===\n");

        for (String filename : datasets) {
            System.out.println(">>> Testing: " + filename);
            Graph g = GraphLoader.loadFromFile(filename);

            if (g == null) {
                System.out.println("Failed to load graph, skipping.\n");
                continue;
            }

            // 1. SCC
            long start = System.nanoTime();
            TarjanSCC scc = new TarjanSCC(g);
            long sccTime = System.nanoTime() - start;

            System.out.println("  SCCs found: " + scc.getSCCs().size());
            System.out.println("  DFS ops: " + scc.getDfsCount());
            System.out.println("  Time: " + sccTime / 1_000_000.0 + " ms");

            // 2. Condensation + Topological Sort
            Graph condensation = scc.buildCondensation();

            start = System.nanoTime();
            List<Integer> topoOrder = TopoSort.kahn(condensation);
            long topoTime = System.nanoTime() - start;

            System.out.println("  Topo order size: " + topoOrder.size());
            System.out.println("  Topo ops: " + TopoSort.getOperations());
            System.out.println("  Time: " + topoTime / 1_000_000.0 + " ms");

            // 3. DAG Shortest Paths
            if (!topoOrder.isEmpty() && condensation.n > 0) {
                // Find source SCC (no incoming edges)
                boolean[] hasIncoming = new boolean[condensation.n];
                for (int u = 0; u < condensation.n; u++) {
                    for (Graph.Edge e : condensation.adj[u]) {
                        hasIncoming[e.to] = true;
                    }
                }

                int sourceSCC = -1;
                for (int i = 0; i < condensation.n; i++) {
                    if (!hasIncoming[i]) {
                        sourceSCC = i;
                        break;
                    }
                }

                if (sourceSCC != -1) {
                    start = System.nanoTime();
                    int[] sp = DagShortestPath.shortestPaths(condensation, sourceSCC);
                    long spTime = System.nanoTime() - start;

                    System.out.println("  Shortest path relaxations: " + DagShortestPath.getRelaxations());
                    System.out.println("  Time: " + spTime / 1_000_000.0 + " ms");

                    // Longest path
                    start = System.nanoTime();
                    int[] lp = DagShortestPath.longestPaths(condensation, sourceSCC);
                    long lpTime = System.nanoTime() - start;

                    System.out.println("  Longest path relaxations: " + DagShortestPath.getRelaxations());
                    System.out.println("  Time: " + lpTime / 1_000_000.0 + " ms");
                } else {
                    System.out.println("  No source SCC found (all have incoming edges)");
                }
            } else {
                System.out.println("  Condensation is empty or has cycles");
            }

            System.out.println();
        }

        System.out.println("=== All Tests Complete ===");
    }
}
