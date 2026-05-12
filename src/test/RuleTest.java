package test;
import life_game.Grid;
import life_game.Rule;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RuleTest {
    @Test
    void testStillLifeBlock() {
        Grid g = new Grid(4, 4);
        // 2x2 方块
        g.setCell(1, 1, true); g.setCell(2, 1, true);
        g.setCell(1, 2, true); g.setCell(2, 2, true);
        Grid next = Rule.nextGeneration(g);
        // 应该保持不变
        assertTrue(next.getCell(1, 1));
        assertTrue(next.getCell(2, 1));
        assertTrue(next.getCell(1, 2));
        assertTrue(next.getCell(2, 2));
    }

    @Test
    void testBlinker() {
        Grid g = new Grid(5, 5);
        g.setCell(2, 1, true); g.setCell(2, 2, true); g.setCell(2, 3, true);
        Grid next = Rule.nextGeneration(g);
        assertTrue(next.getCell(1, 2));
        assertTrue(next.getCell(2, 2));
        assertTrue(next.getCell(3, 2));
    }
}
