import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewFinishedProducts extends JFrame {
    private Font roboto;
    private DefaultTableModel model;
    private JTable table;

    public ViewFinishedProducts() {
        setTitle("View Finished Products");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        roboto = FontUtils.loadRobotoFont(14f);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        add(panel);

        JLabel title = new JLabel("Finished Products Inventory", SwingConstants.CENTER);
        title.setFont(roboto.deriveFont(18f));
        panel.add(title, BorderLayout.NORTH);

        String[] columns = {"Size", "Quantity"};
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

        addBtn.addActionListener(e -> addFinishedProduct());
        updateBtn.addActionListener(e -> updateFinishedProduct());
        deleteBtn.addActionListener(e -> deleteFinishedProduct());
        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu("admin").setVisible(true);
        });

        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (InventoryData.FinishedProduct fp : InventoryData.getFinishedProducts()) {
            model.addRow(new Object[]{fp.size, fp.quantity});
        }
    }

    private void addFinishedProduct() {
        JTextField sizeField = new JTextField();
        JTextField qtyField = new JTextField();

        Object[] inputs = {"Size:", sizeField, "Quantity:", qtyField};

        int result = JOptionPane.showConfirmDialog(this, inputs, "Add Finished Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String size = sizeField.getText().trim();
            String qtyText = qtyField.getText().trim();
            int qty;

            if (size.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Size cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                qty = Integer.parseInt(qtyText);
                if (qty <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            InventoryData.addFinishedProduct(size, qty);
            refreshTable();
        }
    }

    private void updateFinishedProduct() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a finished product to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String size = (String) model.getValueAt(row, 0);
        int currentQty = (int) model.getValueAt(row, 1);

        String qtyText = JOptionPane.showInputDialog(this, "Enter new quantity for " + size, currentQty);
        if (qtyText == null) return; // Cancel

        int qty;
        try {
            qty = Integer.parseInt(qtyText);
            if (qty < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        InventoryData.updateFinishedProduct(size, qty);
        refreshTable();
    }

    private void deleteFinishedProduct() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a finished product to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String size = (String) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete " + size + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            InventoryData.deleteFinishedProduct(size);
            refreshTable();
        }
    }