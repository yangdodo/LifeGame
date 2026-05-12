package life_game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LifeGameFrame extends JFrame {
    private GamePanel gamePanel;
    private ControlPanel controlPanel;
    private GameTimer gameTimer;
    private int generation = 0;

    public LifeGameFrame() {
        setTitle("康威生命游戏");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        gamePanel = new GamePanel();
        controlPanel = new ControlPanel();

        // 计时器回调：演化一代
        ActionListener tickAction = e -> {
            gamePanel.setGrid(Rule.nextGeneration(gamePanel.getGrid()));
            generation++;
            controlPanel.setGeneration(generation);
            controlPanel.setAliveCount(gamePanel.getGrid().aliveCount());
        };
        gameTimer = new GameTimer(200, tickAction);

        // 按钮监听
        controlPanel.addStartListener(e -> gameTimer.start());
        controlPanel.addPauseListener(e -> gameTimer.stop());
        controlPanel.addStepListener(e -> {
            gameTimer.stop();
            tickAction.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "step"));
        });
        controlPanel.addResetListener(e -> {
            gameTimer.stop();
            gamePanel.getGrid().clear();
            generation = 0;
            controlPanel.setGeneration(0);
            controlPanel.setAliveCount(0);
            gamePanel.repaint();
        });

        // 预设图案监听
        controlPanel.addGliderListener(e -> {
            gameTimer.stop();                        // 安全起见先停止演化
            Grid grid = gamePanel.getGrid();
            grid.clear();
            PatternLibrary.placeGlider(grid, 5, 5);
            generation = 0;
            controlPanel.setGeneration(0);
            controlPanel.setAliveCount(grid.aliveCount());
            gamePanel.repaint();
        });
        controlPanel.addBlinkerListener(e -> {
            gameTimer.stop();
            Grid grid = gamePanel.getGrid();
            grid.clear();
            PatternLibrary.placeBlinker(grid, 18, 20);
            generation = 0;
            controlPanel.setGeneration(0);
            controlPanel.setAliveCount(grid.aliveCount());
            gamePanel.repaint();
        });
        controlPanel.addGosperListener(e -> {
            gameTimer.stop();
            Grid grid = gamePanel.getGrid();
            grid.clear();
            PatternLibrary.placeGosperGun(grid, 8, 8);
            generation = 0;
            controlPanel.setGeneration(0);
            controlPanel.setAliveCount(grid.aliveCount());
            gamePanel.repaint();
        });

        controlPanel.addSpeedChangeListener(e -> gameTimer.setInterval(controlPanel.getSpeed()));

        // 布局
        setLayout(new BorderLayout());
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}

