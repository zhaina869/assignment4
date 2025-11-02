package util;

import model.Graph;
import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GraphLoader {
    public static Graph loadFromFile(String filename) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filename)));
            JSONObject json = new JSONObject(content);

            int n = json.getInt("n");
            Graph graph = new Graph(n);

            JSONArray edges = json.getJSONArray("edges");
            for (int i = 0; i < edges.length(); i++) {
                JSONObject edge = edges.getJSONObject(i);
                int u = edge.getInt("u");
                int v = edge.getInt("v");
                int w = edge.getInt("w");
                graph.addEdge(u, v, w);
            }

            return graph;
        } catch (Exception e) {
            System.err.println("Error loading: " + filename);
            e.printStackTrace();
            return null;
        }
    }
}
