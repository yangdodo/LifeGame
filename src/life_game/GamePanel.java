package life_game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GamePanel extends JPanel {
    private Grid grid;
    private int cellSize;
    private static final int DEFAULT_SIZE = 40;

    public GamePanel() {
        this.grid = new Grid(DEFAULT_SIZE, DEFAULT_SIZE);
        this.cellSize = 15; // 每个细胞像素大小
        setPreferredSize(new Dimension(DEFAULT_SIZE * cellSize, DEFAULT_SIZE * cellSize));
        setBackground(Color.WHITE);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / cellSize;
                int row = e.getY() / cellSize;
                grid.toggleCell(col, row);
                repaint();
            }
        });
    }

    public Grid getGrid() { return grid; }
    public void setGrid(Grid newGrid) {
        this.grid = newGrid;
        repaint();
    }

    public int getCellSize() { return cellSize; }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        // 网格线
        g2.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i <= grid.getCols(); i++) {
            g2.drawLine(i * cellSize, 0, i * cellSize, grid.getRows() * cellSize);
        }
        for (int j = 0; j <= grid.getRows(); j++) {
            g2.drawLine(0, j * cellSize, grid.getCols() * cellSize, j * cellSize);
        }
        // 活细胞
        g2.setColor(Color.DARK_GRAY);
        for (int y = 0; y < grid.getRows(); y++) {
            for (int x = 0; x < grid.getCols(); x++) {
                if (grid.getCell(x, y)) {
                    g2.fillRect(x * cellSize + 1, y * cellSize + 1, cellSize - 2, cellSize - 2);
                }
            }
        }
    }
}