package graph.dagsp;

import model.Graph;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DagShortestPathTest {

    @Test
    void testShortestPaths() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 3, 3);

        int[] dist = DagShortestPath.shortestPaths(g, 0);

        assertEquals(0, dist[0]);
        assertEquals(2, dist[1]);
        assertEquals(3, dist[2]);
        assertEquals(6, dist[3]);
    }

    @Test
    void testLongestPaths() {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 3, 3);

        int[] dist = DagShortestPath.longestPaths(g, 0);

        assertEquals(0, dist[0]);
        assertEquals(2, dist[1]);
        assertEquals(5, dist[2]);
        assertEquals(8, dist[3]);
    }

    @Test
    void testCyclicGraphThrows() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1); // цикл

        assertThrows(IllegalArgumentException.class, () -> {
            DagShortestPath.shortestPaths(g, 0);
        });
    }
}
