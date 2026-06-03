import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.swing.table.DefaultTableModel;

public class SimpleLogin extends JFrame {
    public SimpleLogin() {
        setTitle("Plastic Bottle Manufacturing UI");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Font roboto = loadRobotoFont();

        // Define custom colors
        Color deepPurple = new Color(102, 0, 153);    // background purple
        Color lightPurple = new Color(170, 130, 255); // button purple
        Color black = Color.BLACK;
        Color white = Color.WHITE;

        JPanel panel = new JPanel();
        panel.setBackground(deepPurple); // purple background
        panel.setLayout(null);
        add(panel);

        JLabel loginLabel = new JLabel("Welcome!");
        loginLabel.setFont(roboto.deriveFont(18f));
        loginLabel.setForeground(white); // white text
        loginLabel.setBounds(20, 10, 100, 30);
        panel.add(loginLabel);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(roboto);
        usernameLabel.setForeground(white); // white text
        usernameLabel.setBounds(20, 50, 70, 20);
        panel.add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(100, 50, 200, 20);
        usernameField.setBackground(black);    // black background
        usernameField.setForeground(white);    // white text
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(roboto);
        passwordLabel.setForeground(white); // white text
        passwordLabel.setBounds(20, 80, 70, 20);
        panel.add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(100, 80, 200, 20);
        passwordField.setBackground(black);   // black background
        passwordField.setForeground(white);   // white text
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(roboto);
        loginButton.setBounds(210, 120, 90, 25);
        loginButton.setBackground(lightPurple); // light purple button
        loginButton.setForeground(black);       // black text
        panel.add(loginButton);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(roboto);
        exitButton.setBounds(100, 120, 90, 25);
        exitButton.setBackground(lightPurple);
        exitButton.setForeground(black);
        panel.add(exitButton);
        
        
        
        getRootPane().setDefaultButton(loginButton);

        exitButton.addActionListener(e -> System.exit(0));
        loginButton.addActionListener(e -> {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());
            if (user.equals("admin") && pass.equals("1234")) {
                dispose();
                new MainMenu(user).setVisible(true); // Make sure MainMenu class exists
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    Font loadRobotoFont() {
        try {
            Font roboto = Font.createFont(Font.TRUETYPE_FONT, new File("Roboto-Regular.ttf"));
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(roboto);
            return roboto.deriveFont(14f);
        } catch (Exception e) {
            return new Font("SansSerif", Font.PLAIN, 14);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleLogin().setVisible(true));
    }
}