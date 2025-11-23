import javax.swing.*;
import java.awt.event.*;

public class AnimatedCounter {

    private JLabel label;
    private int currentValue = 0;
    private int targetValue = 0;
    private Timer timer;

    public AnimatedCounter(JLabel label) {
        this.label = label;

        timer = new Timer(15, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentValue == targetValue) {
                    timer.stop();
                    return;
                }

                // smooth easing effect
                int diff = targetValue - currentValue;
                int step = Math.max(1, Math.abs(diff) / 10);

                if (diff > 0) currentValue += step;
                else currentValue -= step;

                label.setText(String.valueOf(currentValue));
            }
        });
    }

    public void animateTo(int newValue) {
        targetValue = newValue;
        timer.start();
    }

    public int getCurrentValue() {
        return currentValue;
    }
}
