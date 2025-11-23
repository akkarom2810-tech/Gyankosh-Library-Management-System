import javax.swing.*;
import java.awt.*;

/**
 * Simple login — credentials can be changed here.
 */
public class LoginFrame extends JFrame {

    private static final String USER = "admin";
    private static final String PASS = "admin";

    public LoginFrame() {
        setTitle("Library Login");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        GradientPanel gp = new GradientPanel(new Color(255,160,122), new Color(135,206,250));
        gp.setLayout(null);

        JLabel lblTitle = new JLabel("Library Dashboard");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitle.setBounds(110, 20, 220, 30);
        gp.add(lblTitle);

        JLabel lUser = new JLabel("Username");
        lUser.setBounds(60, 80, 80, 25);
        gp.add(lUser);
        JTextField tfUser = new JTextField();
        tfUser.setBounds(150, 80, 180, 25);
        gp.add(tfUser);

        JLabel lPass = new JLabel("Password");
        lPass.setBounds(60, 120, 80, 25);
        gp.add(lPass);
        JPasswordField pf = new JPasswordField();
        pf.setBounds(150, 120, 180, 25);
        gp.add(pf);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 165, 80, 30);
        gp.add(btnLogin);

        JButton btnQuit = new JButton("Quit");
        btnQuit.setBounds(250, 165, 80, 30);
        gp.add(btnQuit);

        add(gp);

        btnLogin.addActionListener(e -> {
            String u = tfUser.getText().trim();
            String p = new String(pf.getPassword());
            if (USER.equals(u) && PASS.equals(p)) {
                Library lib = Library.load();
                SwingUtilities.invokeLater(() -> new DashboardFrame(lib).setVisible(true));
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnQuit.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
