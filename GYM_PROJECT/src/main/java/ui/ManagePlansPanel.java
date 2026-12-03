package ui;

import models.Plan;
import services.PlanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManagePlansPanel extends JPanel {

    private PlanService planService;
    private JTable table;
    private DefaultTableModel tableModel;

    // Form fields
    private JTextField idField, nameField, durationField, priceField, descField;

    private static final Color BG        = new Color(18, 18, 28);
    private static final Color CARD_BG   = new Color(28, 28, 42);
    private static final Color ORANGE    = new Color(255, 140, 0);
    private static final Color TEXT_GRAY = new Color(150, 150, 170);
    private static final Color TEXT_WHITE= new Color(230, 230, 230);

    public ManagePlansPanel() {
        planService = new PlanService();
        setBackground(BG);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        JLabel title = new JLabel("Manage Membership Plans");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ORANGE);
        add(title, BorderLayout.NORTH);

        add(buildFormPanel(), BorderLayout.WEST);
        add(buildTablePanel(), BorderLayout.CENTER);
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 90)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        panel.setPreferredSize(new Dimension(280, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 4, 7, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel formTitle = new JLabel("Plan Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formTitle.setForeground(ORANGE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(formTitle, gbc);

        gbc.gridwidth = 1;
        idField       = addRow(panel, gbc, "Plan ID:", 1, true);
        nameField     = addRow(panel, gbc, "Plan Name:", 2, false);
        durationField = addRow(panel, gbc, "Duration (Months):", 3, false);
        priceField    = addRow(panel, gbc, "Price (Rs.):", 4, false);
        descField     = addRow(panel, gbc, "Description:", 5, false);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 4, 4, 4);
        JButton addBtn = makeBtn("Add Plan", new Color(39, 174, 96));
        panel.add(addBtn, gbc);

        gbc.gridy = 7; gbc.insets = new Insets(4, 4, 4, 4);
        JButton updateBtn = makeBtn("Update Plan", new Color(52, 152, 219));
        panel.add(updateBtn, gbc);

        gbc.gridy = 8;
        JButton deleteBtn = makeBtn("Delete Plan", new Color(231, 76, 60));
        panel.add(deleteBtn, gbc);

        gbc.gridy = 9;
        JButton clearBtn = makeBtn("Clear", new Color(80, 80, 100));
        panel.add(clearBtn, gbc);

        addBtn.addActionListener(e -> handleAdd());
        updateBtn.addActionListener(e -> handleUpdate());
        deleteBtn.addActionListener(e -> handleDelete());
        clearBtn.addActionListener(e -> clearForm());

        return panel;
    }

    private JTextField addRow(JPanel panel, GridBagConstraints gbc, String label, int row, boolean readOnly) {
        gbc.gridy = row; gbc.gridx = 0;
        JLabel lbl = new JLabel(label);
        lbl.setForeground(TEXT_GRAY);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lbl, gbc);
        JTextField field = new JTextField(12);
        field.setBackground(new Color(38, 38, 55));
        field.setForeground(readOnly ? TEXT_GRAY : TEXT_WHITE);
        field.setCaretColor(ORANGE);
        field.setEditable(!readOnly);
        gbc.gridx = 1;
        panel.add(field, gbc);
        return field;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG);

        String[] cols = {"ID", "Plan Name", "Duration (Months)", "Price (Rs.)", "Description"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        styleTable(table);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.getSelectedRow();
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                durationField.setText(tableModel.getValueAt(row, 2).toString());
                priceField.setText(tableModel.getValueAt(row, 3).toString());
                descField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CARD_BG);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void handleAdd() {
        try {
            String name = nameField.getText().trim();
            int dur = Integer.parseInt(durationField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            String desc = descField.getText().trim();
            if (name.isEmpty()) throw new IllegalArgumentException("Name required");
            Plan p = new Plan(0, name, dur, price, desc);
            if (planService.addPlan(p)) {
                JOptionPane.showMessageDialog(this, "Plan added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duration and Price must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdate() {
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a plan from the table.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int dur = Integer.parseInt(durationField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            Plan p = new Plan(id, nameField.getText().trim(), dur, price, descField.getText().trim());
            if (planService.updatePlan(p)) {
                JOptionPane.showMessageDialog(this, "Plan updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a plan from the table.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete plan: " + nameField.getText() + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idField.getText().trim());
            if (planService.deletePlan(id)) {
                JOptionPane.showMessageDialog(this, "Plan deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        }
    }

    private void clearForm() {
        idField.setText(""); nameField.setText(""); durationField.setText("");
        priceField.setText(""); descField.setText("");
        table.clearSelection();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Plan p : planService.getAllPlans()) {
            tableModel.addRow(new Object[]{
                    p.getPlanId(), p.getName(), p.getDurationMonths(),
                    String.format("%.2f", p.getPrice()), p.getDescription()
            });
        }
    }

    private void styleTable(JTable t) {
        t.setBackground(CARD_BG);
        t.setForeground(TEXT_WHITE);
        t.setGridColor(new Color(50, 50, 70));
        t.setRowHeight(30);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.getTableHeader().setBackground(new Color(38, 38, 60));
        t.getTableHeader().setForeground(ORANGE);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setSelectionBackground(new Color(255, 140, 0, 60));
        t.setSelectionForeground(TEXT_WHITE);
    }

    private JButton makeBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
