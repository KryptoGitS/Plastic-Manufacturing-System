import javax.swing.*;
import java.awt.*;

public class ManufacturePlasticBottle extends JFrame {
    private Font roboto;
    private JComboBox<String> sizeCombo;
    private JTextField quantityField;
    private JButton startBtn, backBtn;

    public ManufacturePlasticBottle() {
        setTitle("Manufacture Plastic Bottle");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        roboto = FontUtils.loadRobotoFont(14f);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.LIGHT_GRAY);
        add(panel);
        panel.setBounds(0, 0, 400, 250);

        JLabel title = new JLabel("Manufacture Plastic Bottle", SwingConstants.CENTER);
        title.setFont(roboto.deriveFont(18f));
        title.setBounds(50, 10, 300, 30);
        panel.add(title);

        JLabel sizeLabel = new JLabel("Select Size:");
        sizeLabel.setFont(roboto);
        sizeLabel.setBounds(50, 60, 100, 25);
        panel.add(sizeLabel);

        sizeCombo = new JComboBox<>(new String[]{"250ML", "500ML", "750ML", "1 Liter"});
        sizeCombo.setFont(roboto);
        sizeCombo.setBounds(150, 60, 150, 25);
        panel.add(sizeCombo);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(roboto);
        quantityLabel.setBounds(50, 100, 100, 25);
        panel.add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(150, 100, 150, 25);
        panel.add(quantityField);

        startBtn = new JButton("Start Manufacturing");
        startBtn.setFont(roboto);
        startBtn.setBounds(50, 150, 250, 35);
        panel.add(startBtn);

        backBtn = new JButton("Back");
        backBtn.setFont(roboto);
        backBtn.setBounds(150, 195, 100, 30);
        panel.add(backBtn);

        startBtn.addActionListener(e -> startManufacturing());
        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu("admin").setVisible(true);
        });
    }

    private void startManufacturing() {
        String size = (String) sizeCombo.getSelectedItem();
        String qtyText = quantityField.getText().trim();

        int qty;
        try {
            qty = Integer.parseInt(qtyText);
            if (qty <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid positive quantity", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!InventoryData.useRawMaterials(qty)) {
            JOptionPane.showMessageDialog(this, "Not enough raw materials to manufacture " + qty + " bottles.", "Insufficient Materials", JOptionPane.ERROR_MESSAGE);
            return;
        }

        startBtn.setEnabled(false);
        backBtn.setEnabled(false);

        new Thread(() -> {
            try {
                for (int i = 0; i < qty; i++) {
                    Thread.sleep(2000);
                }
            } catch (InterruptedException ignored) {}

            InventoryData.addFinishedProduct(size, qty);

            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this,
                        "Manufacturing completed: " + qty + " x " + size + " bottles",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                startBtn.setEnabled(true);
                backBtn.setEnabled(true);
                quantityField.setText("");
            });
        }).start();
    }
}