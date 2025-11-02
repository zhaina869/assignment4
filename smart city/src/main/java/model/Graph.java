package model;

import java.util.*;

//Directed graph representation using adjacency lists.
public class Graph {
    public int n; // Number of vertices
    public List<Edge>[] adj; // Adjacency lists

    @SuppressWarnings("unchecked")
    public Graph(int n) {
        this.n = n;
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    //Add a directed edge from u to v with weight w
    public void addEdge(int u, int v, int w) {
        adj[u].add(new Edge(v, w));
    }

    //Edge representation with destination and weight.
    public static class Edge {
        public int to;
        public int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
}
