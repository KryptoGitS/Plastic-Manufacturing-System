import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    private Font roboto;

    public MainMenu(String username) {
        setTitle("Main Menu - Welcome " + username);
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        roboto = FontUtils.loadRobotoFont(14f);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.LIGHT_GRAY);
        add(panel);
        panel.setBounds(0, 0, 450, 450);

        JLabel titleLabel = new JLabel("Plastic Bottle Manufacturing System", SwingConstants.CENTER);
        titleLabel.setFont(roboto.deriveFont(20f));
        titleLabel.setBounds(25, 20, 400, 30);
        panel.add(titleLabel);

        JButton manufactureBtn = new JButton("Manufacture Plastic Bottle");
        manufactureBtn.setFont(roboto);
        manufactureBtn.setBounds(100, 80, 250, 40);
        panel.add(manufactureBtn);

        JButton viewRawBtn = new JButton("View Raw Materials");
        viewRawBtn.setFont(roboto);
        viewRawBtn.setBounds(100, 130, 250, 40);
        panel.add(viewRawBtn);

        JButton viewFinishedBtn = new JButton("View Finished Products");
        viewFinishedBtn.setFont(roboto);
        viewFinishedBtn.setBounds(100, 180, 250, 40);
        panel.add(viewFinishedBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(roboto);
        logoutBtn.setBounds(175, 340, 100, 30);
        panel.add(logoutBtn);

        manufactureBtn.addActionListener(e -> {
            new ManufacturePlasticBottle().setVisible(true);
            dispose();
        });

        viewRawBtn.addActionListener(e -> {
            new ViewRawMaterials().setVisible(true);
            dispose();
        });

        viewFinishedBtn.addActionListener(e -> {
            new ViewFinishedProducts().setVisible(true);
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new SimpleLogin().setVisible(true);
        });
    }
}