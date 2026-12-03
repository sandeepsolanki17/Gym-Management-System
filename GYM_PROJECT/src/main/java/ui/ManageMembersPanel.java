package ui;

import models.Member;
import services.MemberService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ManageMembersPanel extends JPanel {

    private MemberService memberService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    // Form fields
    private JTextField idField, nameField, phoneField, emailField, ageField, addressField;
    private JComboBox<String> genderCombo;

    private static final Color BG        = new Color(18, 18, 28);
    private static final Color CARD_BG   = new Color(28, 28, 42);
    private static final Color ORANGE    = new Color(255, 140, 0);
    private static final Color TEXT_GRAY = new Color(150, 150, 170);
    private static final Color TEXT_WHITE= new Color(230, 230, 230);

    public ManageMembersPanel() {
        memberService = new MemberService();
        setBackground(BG);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        // Title
        JLabel title = new JLabel("Manage Members");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ORANGE);
        add(title, BorderLayout.NORTH);

        // Left form panel
        JPanel formPanel = buildFormPanel();
        add(formPanel, BorderLayout.WEST);

        // Right table panel
        JPanel tablePanel = buildTablePanel();
        add(tablePanel, BorderLayout.CENTER);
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
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel formTitle = new JLabel("Member Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formTitle.setForeground(ORANGE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(formTitle, gbc);

        gbc.gridwidth = 1;

        idField    = addFormRow(panel, gbc, "Member ID:", 1, true);
        nameField  = addFormRow(panel, gbc, "Full Name:", 2, false);
        phoneField = addFormRow(panel, gbc, "Phone:", 3, false);
        emailField = addFormRow(panel, gbc, "Email:", 4, false);
        ageField   = addFormRow(panel, gbc, "Age:", 5, false);

        // Gender combo
        gbc.gridy = 6; gbc.gridx = 0;
        JLabel gl = new JLabel("Gender:");
        gl.setForeground(TEXT_GRAY);
        panel.add(gl, gbc);
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderCombo.setBackground(new Color(38, 38, 55));
        genderCombo.setForeground(TEXT_WHITE);
        gbc.gridx = 1;
        panel.add(genderCombo, gbc);

        addressField = addFormRow(panel, gbc, "Address:", 7, false);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2; gbc.insets = new Insets(14, 4, 4, 4);
        JButton addBtn = makeButton("Add Member", new Color(39, 174, 96));
        panel.add(addBtn, gbc);

        gbc.gridy = 9; gbc.insets = new Insets(4, 4, 4, 4);
        JButton updateBtn = makeButton("Update Member", new Color(52, 152, 219));
        panel.add(updateBtn, gbc);

        gbc.gridy = 10;
        JButton deleteBtn = makeButton("Delete Member", new Color(231, 76, 60));
        panel.add(deleteBtn, gbc);

        gbc.gridy = 11;
        JButton clearBtn = makeButton("Clear Fields", new Color(80, 80, 100));
        panel.add(clearBtn, gbc);

        addBtn.addActionListener(e -> handleAdd());
        updateBtn.addActionListener(e -> handleUpdate());
        deleteBtn.addActionListener(e -> handleDelete());
        clearBtn.addActionListener(e -> clearForm());

        return panel;
    }

    private JTextField addFormRow(JPanel panel, GridBagConstraints gbc, String label, int row, boolean readOnly) {
        gbc.gridy = row; gbc.gridx = 0; gbc.insets = new Insets(6, 4, 6, 4);
        JLabel lbl = new JLabel(label);
        lbl.setForeground(TEXT_GRAY);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lbl, gbc);
        JTextField field = new JTextField(12);
        field.setBackground(new Color(38, 38, 55));
        field.setForeground(TEXT_WHITE);
        field.setCaretColor(ORANGE);
        field.setEditable(!readOnly);
        if (readOnly) field.setForeground(TEXT_GRAY);
        gbc.gridx = 1;
        panel.add(field, gbc);
        return field;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG);

        // Search bar
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchBar.setBackground(BG);
        searchField = new JTextField(20);
        searchField.setBackground(new Color(38, 38, 55));
        searchField.setForeground(TEXT_WHITE);
        searchField.setCaretColor(ORANGE);
        searchField.putClientProperty("JTextField.placeholderText", "Search by name, phone, email...");
        JButton searchBtn = makeButton("Search", ORANGE);
        searchBtn.setForeground(Color.BLACK);
        JButton showAllBtn = makeButton("Show All", new Color(80, 80, 100));
        searchBar.add(new JLabel("  "));
        searchBar.add(searchField);
        searchBar.add(searchBtn);
        searchBar.add(showAllBtn);
        panel.add(searchBar, BorderLayout.NORTH);

        String[] cols = {"ID", "Name", "Phone", "Email", "Age", "Gender", "Address", "Join Date"};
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
                phoneField.setText(tableModel.getValueAt(row, 2).toString());
                emailField.setText(tableModel.getValueAt(row, 3).toString());
                ageField.setText(tableModel.getValueAt(row, 4).toString());
                genderCombo.setSelectedItem(tableModel.getValueAt(row, 5).toString());
                addressField.setText(tableModel.getValueAt(row, 6).toString());
            }
        });

        searchBtn.addActionListener(e -> {
            List<Member> results = memberService.searchMembers(searchField.getText().trim());
            populateTable(results);
        });
        showAllBtn.addActionListener(e -> refreshTable());

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CARD_BG);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private void handleAdd() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int age = ageField.getText().trim().isEmpty() ? 0 : Integer.parseInt(ageField.getText().trim());
            Member m = new Member(0, nameField.getText().trim(), phoneField.getText().trim(),
                    emailField.getText().trim(), age, genderCombo.getSelectedItem().toString(),
                    addressField.getText().trim(), LocalDate.now().toString());
            if (memberService.addMember(m)) {
                JOptionPane.showMessageDialog(this, "Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdate() {
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a member from the table.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int age = ageField.getText().trim().isEmpty() ? 0 : Integer.parseInt(ageField.getText().trim());
            Member m = new Member(id, nameField.getText().trim(), phoneField.getText().trim(),
                    emailField.getText().trim(), age, genderCombo.getSelectedItem().toString(),
                    addressField.getText().trim(), LocalDate.now().toString());
            if (memberService.updateMember(m)) {
                JOptionPane.showMessageDialog(this, "Member updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a member from the table.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete member: " + nameField.getText() + "? This will also remove their memberships.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idField.getText().trim());
            if (memberService.deleteMember(id)) {
                JOptionPane.showMessageDialog(this, "Member deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); refreshTable();
            }
        }
    }

    private void clearForm() {
        idField.setText(""); nameField.setText(""); phoneField.setText("");
        emailField.setText(""); ageField.setText(""); addressField.setText("");
        genderCombo.setSelectedIndex(0);
        table.clearSelection();
    }

    public void refreshTable() {
        populateTable(memberService.getAllMembers());
    }

    private void populateTable(List<Member> members) {
        tableModel.setRowCount(0);
        for (Member m : members) {
            tableModel.addRow(new Object[]{
                    m.getMemberId(), m.getName(), m.getPhone(), m.getEmail(),
                    m.getAge(), m.getGender(), m.getAddress(), m.getJoinDate()
            });
        }
    }

    private void styleTable(JTable t) {
        t.setBackground(CARD_BG);
        t.setForeground(TEXT_WHITE);
        t.setGridColor(new Color(50, 50, 70));
        t.setRowHeight(28);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.getTableHeader().setBackground(new Color(38, 38, 60));
        t.getTableHeader().setForeground(ORANGE);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setSelectionBackground(new Color(255, 140, 0, 60));
        t.setSelectionForeground(TEXT_WHITE);
    }

    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(text.equals("Clear Fields") || text.equals("Show All") ? TEXT_WHITE : Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
