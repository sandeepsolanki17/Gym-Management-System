package ui;

import models.Member;
import models.Plan;
import services.MemberService;
import services.MembershipService;
import services.PlanService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class IssueMembershipPanel extends JPanel {

    private MemberService memberService;
    private PlanService planService;
    private MembershipService membershipService;

    private JComboBox<Member> memberCombo;
    private JComboBox<Plan> planCombo;
    private JTextField startDateField, endDateField, amountField, paymentDateField;
    private JTextArea summaryArea;

    private static final Color BG        = new Color(18, 18, 28);
    private static final Color CARD_BG   = new Color(28, 28, 42);
    private static final Color ORANGE    = new Color(255, 140, 0);
    private static final Color TEXT_GRAY = new Color(150, 150, 170);
    private static final Color TEXT_WHITE= new Color(230, 230, 230);

    public IssueMembershipPanel() {
        memberService     = new MemberService();
        planService       = new PlanService();
        membershipService = new MembershipService();
        setBackground(BG);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initComponents();
    }

    private void initComponents() {
        JLabel title = new JLabel("Issue Membership");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ORANGE);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 20, 0));
        center.setBackground(BG);
        center.add(buildIssueForm());
        center.add(buildSummaryPanel());
        add(center, BorderLayout.CENTER);
    }

    private JPanel buildIssueForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 90)),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 6, 9, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("New Membership Form");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        heading.setForeground(ORANGE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(heading, gbc);

        // Member select
        gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
        panel.add(styledLabel("Select Member:"), gbc);
        memberCombo = new JComboBox<>();
        memberCombo.setBackground(new Color(38, 38, 55));
        memberCombo.setForeground(TEXT_WHITE);
        gbc.gridx = 1;
        panel.add(memberCombo, gbc);

        // Plan select
        gbc.gridy = 2; gbc.gridx = 0;
        panel.add(styledLabel("Select Plan:"), gbc);
        planCombo = new JComboBox<>();
        planCombo.setBackground(new Color(38, 38, 55));
        planCombo.setForeground(TEXT_WHITE);
        gbc.gridx = 1;
        panel.add(planCombo, gbc);

        // Start date
        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(styledLabel("Start Date:"), gbc);
        startDateField = styledField(LocalDate.now().toString());
        gbc.gridx = 1;
        panel.add(startDateField, gbc);

        // End date (auto calculated)
        gbc.gridy = 4; gbc.gridx = 0;
        panel.add(styledLabel("End Date (auto):"), gbc);
        endDateField = styledField("");
        endDateField.setEditable(false);
        endDateField.setForeground(new Color(100, 200, 100));
        gbc.gridx = 1;
        panel.add(endDateField, gbc);

        // Amount
        gbc.gridy = 5; gbc.gridx = 0;
        panel.add(styledLabel("Amount (Rs.):"), gbc);
        amountField = styledField("");
        amountField.setEditable(false);
        amountField.setForeground(new Color(255, 200, 60));
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        // Payment date
        gbc.gridy = 6; gbc.gridx = 0;
        panel.add(styledLabel("Payment Date:"), gbc);
        paymentDateField = styledField(LocalDate.now().toString());
        gbc.gridx = 1;
        panel.add(paymentDateField, gbc);

        // Issue button
        gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 6, 6, 6);
        JButton issueBtn = new JButton("✅  ISSUE MEMBERSHIP");
        issueBtn.setBackground(ORANGE);
        issueBtn.setForeground(Color.BLACK);
        issueBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        issueBtn.setFocusPainted(false);
        issueBtn.setBorderPainted(false);
        issueBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        issueBtn.setPreferredSize(new Dimension(200, 44));
        panel.add(issueBtn, gbc);

        // Auto-fill end date and amount when plan changes
        planCombo.addActionListener(e -> updateAutoFields());
        startDateField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateAutoFields(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e)  { updateAutoFields(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e)  { updateAutoFields(); }
        });

        issueBtn.addActionListener(e -> handleIssue());
        loadCombos();

        return panel;
    }

    private JPanel buildSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 90)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel heading = new JLabel("📋  How It Works");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        heading.setForeground(ORANGE);
        panel.add(heading, BorderLayout.NORTH);

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setBackground(CARD_BG);
        summaryArea.setForeground(TEXT_WHITE);
        summaryArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        summaryArea.setText(
                "1. Select the member from the dropdown.\n\n" +
                "2. Choose a membership plan.\n\n" +
                "3. Set the start date (today by default).\n\n" +
                "4. End date and amount are filled automatically based on the plan.\n\n" +
                "5. Confirm the payment date.\n\n" +
                "6. Click 'ISSUE MEMBERSHIP' to save.\n\n" +
                "─────────────────────────────\n\n" +
                "The membership will be marked as 'Active'.\n\n" +
                "You can view all issued memberships in the\nPayment History section."
        );

        panel.add(summaryArea, BorderLayout.CENTER);
        return panel;
    }

    private void loadCombos() {
        memberCombo.removeAllItems();
        for (Member m : memberService.getAllMembers()) {
            memberCombo.addItem(m);
        }

        planCombo.removeAllItems();
        for (Plan p : planService.getAllPlans()) {
            planCombo.addItem(p);
        }
        updateAutoFields();
    }

    private void updateAutoFields() {
        Plan selected = (Plan) planCombo.getSelectedItem();
        if (selected == null) return;

        try {
            LocalDate start = LocalDate.parse(startDateField.getText().trim());
            LocalDate end = start.plusMonths(selected.getDurationMonths());
            endDateField.setText(end.toString());
            amountField.setText(String.format("%.2f", selected.getPrice()));
        } catch (Exception ex) {
            endDateField.setText("Invalid start date");
        }
    }

    private void handleIssue() {
        Member member = (Member) memberCombo.getSelectedItem();
        Plan plan     = (Plan) planCombo.getSelectedItem();

        if (member == null || plan == null) {
            JOptionPane.showMessageDialog(this, "Please select a member and a plan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String startDate   = startDateField.getText().trim();
        String endDate     = endDateField.getText().trim();
        String paymentDate = paymentDateField.getText().trim();

        if (startDate.isEmpty() || endDate.isEmpty() || paymentDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all date fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double amount = plan.getPrice();

        int confirm = JOptionPane.showConfirmDialog(this,
                String.format("Issue '%s' plan to %s for Rs.%.0f?\nValid: %s to %s",
                        plan.getName(), member.getName(), amount, startDate, endDate),
                "Confirm Membership", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = membershipService.issueMembership(
                    member.getMemberId(), plan.getPlanId(),
                    startDate, endDate, amount, paymentDate);
            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Membership issued successfully!\n" + member.getName() + " is now enrolled in: " + plan.getName(),
                        "Success ✅", JOptionPane.INFORMATION_MESSAGE);
                startDateField.setText(LocalDate.now().toString());
                paymentDateField.setText(LocalDate.now().toString());
                updateAutoFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to issue membership. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void refreshCombos() {
        loadCombos();
    }

    private JLabel styledLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT_GRAY);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return l;
    }

    private JTextField styledField(String defaultVal) {
        JTextField f = new JTextField(defaultVal, 14);
        f.setBackground(new Color(38, 38, 55));
        f.setForeground(TEXT_WHITE);
        f.setCaretColor(ORANGE);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 110)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return f;
    }
}
