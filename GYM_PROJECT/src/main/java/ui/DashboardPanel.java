package ui;

import services.MemberService;
import services.MembershipService;
import services.PlanService;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private MemberService memberService;
    private MembershipService membershipService;
    private PlanService planService;

    private JLabel totalMembersVal;
    private JLabel activeMembershipsVal;
    private JLabel totalRevenueVal;
    private JLabel expiringSoonVal;
    private JLabel totalPlansVal;

    private static final Color BG           = new Color(18, 18, 28);
    private static final Color ORANGE       = new Color(255, 140, 0);
    private static final Color TEXT_WHITE   = new Color(230, 230, 230);
    private static final Color TEXT_GRAY    = new Color(150, 150, 170);

    public DashboardPanel() {
        memberService = new MemberService();
        membershipService = new MembershipService();
        planService = new PlanService();
        setBackground(BG);
        setLayout(new BorderLayout());
        initComponents();
        refreshStats();
    }

    private void initComponents() {
        // Title
        JLabel title = new JLabel("  Dashboard Overview", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(ORANGE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        title.setOpaque(false);
        add(title, BorderLayout.NORTH);

        // Cards Grid
        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));
        grid.setBackground(BG);
        grid.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        totalMembersVal      = new JLabel("0", SwingConstants.CENTER);
        activeMembershipsVal = new JLabel("0", SwingConstants.CENTER);
        totalRevenueVal      = new JLabel("Rs.0", SwingConstants.CENTER);
        expiringSoonVal      = new JLabel("0", SwingConstants.CENTER);
        totalPlansVal        = new JLabel("0", SwingConstants.CENTER);

        grid.add(buildCard("👥 Total Members",      totalMembersVal,      new Color(52, 152, 219)));
        grid.add(buildCard("✅ Active Memberships",  activeMembershipsVal, new Color(39, 174, 96)));
        grid.add(buildCard("💰 Total Revenue",       totalRevenueVal,      new Color(255, 140, 0)));
        grid.add(buildCard("⚠️ Expiring in 7 Days", expiringSoonVal,      new Color(231, 76, 60)));
        grid.add(buildCard("📋 Total Plans",         totalPlansVal,        new Color(142, 68, 173)));
        grid.add(buildWelcomeCard());

        add(grid, BorderLayout.CENTER);
    }

    private JPanel buildCard(String title, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(28, 28, 42));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(TEXT_GRAY);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(accent);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildWelcomeCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255, 140, 0, 30));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ORANGE, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel label = new JLabel("<html><b style='font-size:14px'>Welcome, Admin!</b><br><br>" +
                "<span style='color:#aaa'>Manage your gym members,<br>plans, and memberships here.</span></html>");
        label.setForeground(TEXT_WHITE);
        card.add(label, BorderLayout.CENTER);
        return card;
    }

    public void refreshStats() {
        totalMembersVal.setText(String.valueOf(memberService.getTotalMembers()));
        activeMembershipsVal.setText(String.valueOf(membershipService.getActiveMembershipsCount()));
        totalRevenueVal.setText("Rs." + String.format("%.0f", membershipService.getTotalRevenue()));
        expiringSoonVal.setText(String.valueOf(membershipService.getExpiringSoonCount()));
        totalPlansVal.setText(String.valueOf(planService.getTotalPlans()));
    }
}
