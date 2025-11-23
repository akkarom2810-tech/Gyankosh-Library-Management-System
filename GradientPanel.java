import javax.swing.*;
import java.awt.*;

/**
 * Simple reusable gradient panel.
 */
public class GradientPanel extends JPanel {
    private Color start;
    private Color end;

    public GradientPanel(Color start, Color end) {
        this.start = start;
        this.end = end;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        int w = getWidth(), h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, start, w, h, end);
        g2.setPaint(gp);
        g2.fillRect(0, 0, w, h);
        g2.dispose();
        super.paintComponent(g);
    }
}
