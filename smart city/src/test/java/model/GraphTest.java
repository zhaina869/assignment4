package model;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    @Test
    void testAddAndRetrieveEdges() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 10);
        g.addEdge(1, 2, 5);

        assertEquals(1, g.adj[0].size());
        assertEquals(10, g.adj[0].get(0).weight);
        assertEquals(2, g.adj[1].get(0).to);
        assertEquals(5, g.adj[1].get(0).weight);
    }
}

