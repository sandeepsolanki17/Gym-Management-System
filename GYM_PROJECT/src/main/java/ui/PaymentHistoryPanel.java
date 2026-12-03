package ui;

import models.Membership;
import services.MembershipService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class PaymentHistoryPanel extends JPanel {

    private MembershipService membershipService;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel totalRevenueLabel;

    private static final Color BG        = new Color(18, 18, 28);
    private static final Color CARD_BG   = new Color(28, 28, 42);
    private static final Color ORANGE    = new Color(255, 140, 0);
    private static final Color TEXT_GRAY = new Color(150, 150, 170);
    private static final Color TEXT_WHITE= new Color(230, 230, 230);
    private static final Color GREEN     = new Color(39, 174, 96);

    public PaymentHistoryPanel() {
        membershipService = new MembershipService();
        setBackground(BG);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        // Header row
        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setBackground(BG);

        JLabel title = new JLabel("Payment & Membership History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ORANGE);
        headerRow.add(title, BorderLayout.WEST);

        totalRevenueLabel = new JLabel("Total Revenue: Rs.0");
        totalRevenueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        totalRevenueLabel.setForeground(GREEN);
        headerRow.add(totalRevenueLabel, BorderLayout.EAST);

        add(headerRow, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID", "Member Name", "Plan", "Start Date", "End Date", "Amount Paid (Rs.)", "Payment Date", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        styleTable(table);

        // Color rows based on status
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, val, isSelected, hasFocus, row, col);
                String status = (String) tableModel.getValueAt(row, 7);
                if (!isSelected) {
                    c.setBackground(CARD_BG);
                    c.setForeground(TEXT_WHITE);
                    if ("Active".equals(status) && col == 7) {
                        c.setForeground(new Color(80, 220, 80));
                    } else if ("Expired".equals(status) && col == 7) {
                        c.setForeground(new Color(231, 76, 60));
                    }
                } else {
                    c.setBackground(new Color(255, 140, 0, 80));
                    c.setForeground(TEXT_WHITE);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CARD_BG);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 90)));
        add(scroll, BorderLayout.CENTER);

        // Bottom stats bar
        JPanel statsBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 8));
        statsBar.setBackground(CARD_BG);
        statsBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(60, 60, 90)));

        JButton refreshBtn = new JButton("🔄  Refresh");
        refreshBtn.setBackground(new Color(52, 73, 94));
        refreshBtn.setForeground(TEXT_WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setBorderPainted(false);
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        refreshBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshBtn.addActionListener(e -> refreshTable());

        JLabel hint = new JLabel("  Showing all issued memberships. Status 'Active' means membership is still valid.");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hint.setForeground(TEXT_GRAY);

        statsBar.add(refreshBtn);
        statsBar.add(hint);
        add(statsBar, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        List<Membership> list = membershipService.getAllMemberships();
        double total = 0;
        for (Membership m : list) {
            tableModel.addRow(new Object[]{
                    m.getMembershipId(),
                    m.getMemberName(),
                    m.getPlanName(),
                    m.getStartDate(),
                    m.getEndDate(),
                    String.format("%.2f", m.getAmountPaid()),
                    m.getPaymentDate(),
                    m.getStatus()
            });
            total += m.getAmountPaid();
        }
        totalRevenueLabel.setText("Total Revenue: Rs." + String.format("%.2f", total));
    }

    private void styleTable(JTable t) {
        t.setBackground(CARD_BG);
        t.setForeground(TEXT_WHITE);
        t.setGridColor(new Color(50, 50, 70));
        t.setRowHeight(32);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.getTableHeader().setBackground(new Color(38, 38, 60));
        t.getTableHeader().setForeground(ORANGE);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setShowGrid(true);
        t.setIntercellSpacing(new Dimension(1, 1));
    }
}
