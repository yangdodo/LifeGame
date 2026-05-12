package life_game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel {
    private JButton startBtn;
    private JButton pauseBtn;
    private JButton stepBtn;
    private JButton resetBtn;
    private JButton gliderBtn;
    private JButton blinkerBtn;
    private JButton gosperBtn;
    private JSlider speedSlider;
    private JLabel genLabel;
    private JLabel aliveLabel;
    private int generation = 0;

    public ControlPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        // 运行控制按钮
        startBtn = new JButton("▶ 开始");
        pauseBtn = new JButton("⏸ 暂停");
        stepBtn = new JButton("⏭ 单步");
        resetBtn = new JButton("⟳ 重置");

        add(startBtn, gbc);
        add(pauseBtn, gbc);
        add(stepBtn, gbc);
        add(resetBtn, gbc);

        // 预设图案按钮
        gliderBtn = new JButton("🔹 滑翔机");
        blinkerBtn = new JButton("🔸 振荡子");
        gosperBtn = new JButton("🔺 高斯帕机枪");
        add(new JLabel("预设图案"), gbc);
        add(gliderBtn, gbc);
        add(blinkerBtn, gbc);
        add(gosperBtn, gbc);

        // 速度滑块
        speedSlider = new JSlider(JSlider.HORIZONTAL, 30, 1000, 200);
        speedSlider.setMajorTickSpacing(200);
        speedSlider.setMinorTickSpacing(50);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        add(new JLabel("演化速度 (ms)"), gbc);
        add(speedSlider, gbc);

        genLabel = new JLabel("代数: 0");
        aliveLabel = new JLabel("存活: 0");
        add(genLabel, gbc);
        add(aliveLabel, gbc);
    }

    // 已有的监听器注册方法
    public void addStartListener(ActionListener l) { startBtn.addActionListener(l); }
    public void addPauseListener(ActionListener l) { pauseBtn.addActionListener(l); }
    public void addStepListener(ActionListener l) { stepBtn.addActionListener(l); }
    public void addResetListener(ActionListener l) { resetBtn.addActionListener(l); }
    public void addSpeedChangeListener(javax.swing.event.ChangeListener l) {
        speedSlider.addChangeListener(l);
    }
    public int getSpeed() { return speedSlider.getValue(); }
    public void setGeneration(int gen) { generation = gen; genLabel.setText("代数: " + gen); }
    public void setAliveCount(int cnt) { aliveLabel.setText("存活: " + cnt); }

    // 新添加的预设按钮监听器注册
    public void addGliderListener(ActionListener l) { gliderBtn.addActionListener(l); }
    public void addBlinkerListener(ActionListener l) { blinkerBtn.addActionListener(l); }
    public void addGosperListener(ActionListener l) { gosperBtn.addActionListener(l); }
}
