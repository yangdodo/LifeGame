package life_game;
public class Rule {
    public static Grid nextGeneration(Grid current) {
        Grid next = current.clone();
        for (int y = 0; y < current.getRows(); y++) {
            for (int x = 0; x < current.getCols(); x++) {
                boolean wasAlive = current.getCell(x, y);
                int neighbors = current.countLiveNeighbors(x, y);
                boolean willLive = applyRule(wasAlive, neighbors);
                next.setCell(x, y, willLive);
            }
        }
        return next;
    }

    private static boolean applyRule(boolean alive, int neighbors) {
        if (alive) {
            return neighbors == 2 || neighbors == 3;
        } else {
            return neighbors == 3;
        }
    }
}