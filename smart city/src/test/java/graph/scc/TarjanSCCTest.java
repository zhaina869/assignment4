package graph.scc;



import model.Graph;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TarjanSCCTest {

    @Test
    void testSimpleSCC() {
        Graph g = new Graph(3);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1);

        TarjanSCC scc = new TarjanSCC(g);
        List<List<Integer>> comps = scc.getSCCs();

        assertEquals(1, comps.size()); // Всё в одной компоненте
        assertTrue(comps.get(0).contains(0));
        assertTrue(comps.get(0).contains(1));
        assertTrue(comps.get(0).contains(2));
    }
}
