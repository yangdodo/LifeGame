package life_game;
public class Grid {
    private final int rows;
    private final int cols;
    private boolean[][] cells;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new boolean[rows][cols];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public boolean getCell(int x, int y) {
        if (x >= 0 && x < cols && y >= 0 && y < rows) {
            return cells[y][x];
        }
        return false; // 边界外视为死亡
    }

    public void setCell(int x, int y, boolean alive) {
        if (x >= 0 && x < cols && y >= 0 && y < rows) {
            cells[y][x] = alive;
        }
    }

    public void toggleCell(int x, int y) {
        if (x >= 0 && x < cols && y >= 0 && y < rows) {
            cells[y][x] = !cells[y][x];
        }
    }

    public int countLiveNeighbors(int x, int y) {
        int count = 0;
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                if (dx == 0 && dy == 0) continue;
                if (getCell(x + dx, y + dy)) count++;
            }
        }
        return count;
    }

    public void clear() {
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                cells[y][x] = false;
            }
        }
    }

    public Grid clone() {
        Grid newGrid = new Grid(rows, cols);
        for (int y = 0; y < rows; y++) {
            System.arraycopy(this.cells[y], 0, newGrid.cells[y], 0, cols);
        }
        return newGrid;
    }

    public int aliveCount() {
        int cnt = 0;
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                if (cells[y][x]) cnt++;
            }
        }
        return cnt;
    }
}