import javax.swing.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.awt.*;
import javax.swing.*;


/**
 * Generates simple circular colored icons with a single letter.
 * Avoids external image dependencies.
 */
public class IconFactory {

    public static Icon makeIcon(Color color, String letter, int size) {
        return new ImageIcon(drawIcon(color, letter, size));
    }

    private static Image drawIcon(Color color, String letter, int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // circle
        g.setColor(color);
        g.fill(new Ellipse2D.Double(0, 0, size, size));

        // letter
        g.setFont(new Font("SansSerif", Font.BOLD, size/2));
        FontMetrics fm = g.getFontMetrics();
        int tw = fm.stringWidth(letter);
        int th = fm.getAscent();
        g.setColor(Color.white);
        g.drawString(letter, (size - tw)/2, (size + th)/2 - 3);

        g.dispose();
        return img;
    }
}
