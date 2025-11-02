package graph.scc;

import model.Graph;
import java.util.*;


 // Tarjan's algorithm for finding Strongly Connected Components (SCCs).

public class TarjanSCC {
    private Graph graph;
    private int[] index;
    private int[] lowlink;
    private boolean[] onStack;
    private Stack<Integer> stack;
    private List<List<Integer>> sccs;
    private int idx;
    private int dfsCount = 0;

    public TarjanSCC(Graph graph) {
        this.graph = graph;
        this.index = new int[graph.n];
        Arrays.fill(index, -1);
        this.lowlink = new int[graph.n];
        this.onStack = new boolean[graph.n];
        this.stack = new Stack<>();
        this.sccs = new ArrayList<>();
        this.idx = 0;

        for (int v = 0; v < graph.n; v++) {
            if (index[v] == -1) {
                dfs(v);
            }
        }
    }

    private void dfs(int v) {
        index[v] = lowlink[v] = idx++;
        stack.push(v);
        onStack[v] = true;
        dfsCount++;

        for (Graph.Edge e : graph.adj[v]) {
            int w = e.to;
            if (index[w] == -1) {
                dfs(w);
                lowlink[v] = Math.min(lowlink[v], lowlink[w]);
            } else if (onStack[w]) {
                lowlink[v] = Math.min(lowlink[v], index[w]);
            }
        }

        if (lowlink[v] == index[v]) {
            List<Integer> scc = new ArrayList<>();
            int w;
            do {
                w = stack.pop();
                onStack[w] = false;
                scc.add(w);
            } while (w != v);
            sccs.add(scc);
        }
    }

    public List<List<Integer>> getSCCs() {
        return sccs;
    }

    public int getDfsCount() {
        return dfsCount;
    }


     //Build condensation graph (DAG of SCCs).
    public Graph buildCondensation() {
        int[] sccId = new int[graph.n];
        for (int i = 0; i < sccs.size(); i++) {
            for (int v : sccs.get(i)) {
                sccId[v] = i;
            }
        }

        Graph condensation = new Graph(sccs.size());
        Set<String> edges = new HashSet<>();

        for (int u = 0; u < graph.n; u++) {
            for (Graph.Edge e : graph.adj[u]) {
                int v = e.to;
                if (sccId[u] != sccId[v]) {
                    String edgeKey = sccId[u] + "->" + sccId[v];
                    if (!edges.contains(edgeKey)) {
                        condensation.addEdge(sccId[u], sccId[v], e.weight);
                        edges.add(edgeKey);
                    }
                }
            }
        }

        return condensation;
    }
}
