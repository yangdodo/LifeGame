package test;
import life_game.Grid;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class GridTest {
    @Test
    void testNeighborCount() {
        Grid g = new Grid(3, 3);
        // 设置中心周围
        g.setCell(0, 0, true);
        g.setCell(0, 1, true);
        g.setCell(0, 2, true);
        assertEquals(3, g.countLiveNeighbors(1, 1));
    }

    @Test
    void testToggle() {
        Grid g = new Grid(5, 5);
        assertFalse(g.getCell(2, 2));
        g.toggleCell(2, 2);
        assertTrue(g.getCell(2, 2));
    }

    @Test
    void testBoundary() {
        Grid g = new Grid(3, 3);
        assertFalse(g.getCell(-1, 0));   // 边界外返回 false
        assertFalse(g.getCell(3, 0));
    }
}