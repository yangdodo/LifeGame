package life_game;
import javax.swing.*;
import java.awt.event.ActionListener;
public class GameTimer {
    private Timer swingTimer;
    private int interval;
    private boolean running;

    public GameTimer(int interval, ActionListener callback) {
        this.interval = interval;
        this.swingTimer = new Timer(interval, callback);
        this.running = false;
    }

    public void start() {
        if (!running) {
            swingTimer.start();
            running = true;
        }
    }

    public void stop() {
        if (running) {
            swingTimer.stop();
            running = false;
        }
    }

    public void setInterval(int ms) {
        this.interval = ms;
        swingTimer.setDelay(ms);
    }

    public boolean isRunning() {
        return running;
    }
}