import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.Border;


/**
 * Animated dark-theme dashboard button with:
 * - Hover scale animation
 * - Soft neon glow on hover
 * - Dark matte background
 * - Smooth transitions using Timer
 */
public class AnimatedButton extends JButton {

    private float scale = 1.0f;
    private boolean hovering = false;
    private Timer animTimer;

    public AnimatedButton(String text, Icon icon) {
        super(text, icon);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setForeground(Color.black);
        setFont(new Font("SansSerif", Font.BOLD, 14));
        setHorizontalAlignment(SwingConstants.LEFT);
        setIconTextGap(12);

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Animation timer 60 FPS approx
        animTimer = new Timer(16, e -> animate());

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hovering = true; animTimer.start(); }
            @Override public void mouseExited(MouseEvent e) { hovering = false; animTimer.start(); }
        });
    }

    private void animate() {
        if (hovering) {
            scale += 0.03f;
            if (scale > 1.08f) scale = 1.08f;
        } else {
            scale -= 0.03f;
            if (scale < 1.0f) {
                scale = 1.0f;
                animTimer.stop();
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        int w = getWidth();
        int h = getHeight();

        // Center scaling animation
        g2.translate(w / 2, h / 2);
        g2.scale(scale, scale);
        g2.translate(-w / 2, -h / 2);

        // ===== DARK THEME BACKGROUND =====
        // Matte dark charcoal
        Color bgDark = new Color(20, 20, 20, 200);

        // Glow color when hovering
        Color glow = hovering ? new Color(0, 150, 255, 130) : new Color(0, 0, 0, 0);

        // Outer glow (neon effect)
        g2.setColor(glow);
        g2.fillRoundRect(-2, -2, w + 4, h + 4, 18, 18);

        // Button background
        g2.setColor(bgDark);
        g2.fillRoundRect(0, 0, w, h, 16, 16);

        // Draw text + icon
        super.paintComponent(g2);

        g2.dispose();
    }

    @Override
    public void setContentAreaFilled(boolean b) {
        // prevent default painting
    }

    @Override
    public void setBorder(Border border) {
        // ignore borders
    }
}
