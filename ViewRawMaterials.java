import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewRawMaterials extends JFrame {
    private Font roboto;
    private DefaultTableModel model;
    private JTable table;

    public ViewRawMaterials() {
        setTitle("View Raw Materials");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        roboto = FontUtils.loadRobotoFont(14f);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        add(panel);

        JLabel title = new JLabel("Raw Materials Inventory", SwingConstants.CENTER);
        title.setFont(roboto.deriveFont(18f));
        panel.add(title, BorderLayout.NORTH);

        String[] columns = {"Name", "Quantity (Kg)"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setFont(roboto);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.LIGHT_GRAY);
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton backBtn = new JButton("Back");
        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(backBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addRawMaterial());
        updateBtn.addActionListener(e -> updateRawMaterial());
        deleteBtn.addActionListener(e -> deleteRawMaterial());
        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu("admin").setVisible(true);
        });

        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (InventoryData.RawMaterial rm : InventoryData.getRawMaterials()) {
            model.addRow(new Object[]{rm.name, rm.quantity});
        }
    }

    private void addRawMaterial() {
        JTextField nameField = new JTextField();
        JTextField qtyField = new JTextField();

        Object[] inputs = {"Name:", nameField, "Quantity (Kg):", qtyField};

        int result = JOptionPane.showConfirmDialog(this, inputs, "Add Raw Material", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            String qtyText = qtyField.getText().trim();
            int qty;

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!isValidRawMaterialName(name)) {
                JOptionPane.showMessageDialog(this,
                        "Invalid raw material name.\nOnly 'Petroleum Hydrocarbons' or 'Additives' are allowed.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                qty = Integer.parseInt(qtyText);
                if (qty <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            InventoryData.addRawMaterial(name, qty);
            refreshTable();
        }
    }

    private boolean isValidRawMaterialName(String name) {
        return name.equalsIgnoreCase("Petroleum Hydrocarbons") || name.equalsIgnoreCase("Additives");
    }

    private void updateRawMaterial() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a raw material to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = (String) model.getValueAt(row, 0);
        int currentQty = (int) model.getValueAt(row, 1);

        String qtyText = JOptionPane.showInputDialog(this, "Enter new quantity for " + name, currentQty);
        if (qtyText == null) return; // Cancel

        int qty;
        try {
            qty = Integer.parseInt(qtyText);
            if (qty < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        InventoryData.updateRawMaterial(name, qty);
        refreshTable();
    }

    private void deleteRawMaterial() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a raw material to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String name = (String) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete " + name + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            InventoryData.deleteRawMaterial(name);
            refreshTable();
        }
    }
}
