package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContentPanel;

    private DashboardPanel dashboardPanel;
    private ManageMembersPanel manageMembersPanel;
    private ManagePlansPanel managePlansPanel;
    private IssueMembershipPanel issueMembershipPanel;
    private PaymentHistoryPanel paymentHistoryPanel;

    private static final Color SIDEBAR_BG    = new Color(15, 15, 25);
    private static final Color HEADER_BG     = new Color(20, 20, 35);
    private static final Color ORANGE        = new Color(255, 140, 0);
    private static final Color BTN_NORMAL    = new Color(30, 30, 48);
    private static final Color BTN_HOVER     = new Color(255, 140, 0, 40);
    private static final Color BTN_ACTIVE    = new Color(255, 140, 0, 70);
    private static final Color TEXT_WHITE    = new Color(220, 220, 230);
    private static final Color TEXT_GRAY     = new Color(130, 130, 150);

    private JButton activeButton = null;

    public DashboardFrame() {
        setTitle("FitPro Gym Management System");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // ── TOP HEADER ──────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_BG);
        header.setPreferredSize(new Dimension(getWidth(), 58));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ORANGE));

        JLabel appTitle = new JLabel("   🏋  FitPro Gym Management System");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        appTitle.setForeground(ORANGE);
        header.add(appTitle, BorderLayout.WEST);

        JLabel dateLabel = new JLabel(java.time.LocalDate.now() + "   ");
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dateLabel.setForeground(TEXT_GRAY);
        header.add(dateLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ── CARD LAYOUT (main content) ───────────────────────────────
        cardLayout        = new CardLayout();
        mainContentPanel  = new JPanel(cardLayout);
        mainContentPanel.setBackground(new Color(18, 18, 28));

        dashboardPanel       = new DashboardPanel();
        manageMembersPanel   = new ManageMembersPanel();
        managePlansPanel     = new ManagePlansPanel();
        issueMembershipPanel = new IssueMembershipPanel();
        paymentHistoryPanel  = new PaymentHistoryPanel();

        mainContentPanel.add(dashboardPanel,       "Dashboard");
        mainContentPanel.add(manageMembersPanel,   "Members");
        mainContentPanel.add(managePlansPanel,     "Plans");
        mainContentPanel.add(issueMembershipPanel, "Issue");
        mainContentPanel.add(paymentHistoryPanel,  "Payments");

        // ── LEFT SIDEBAR ─────────────────────────────────────────────
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(210, getHeight()));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(40, 40, 60)));

        // Gym logo area
        JPanel logoArea = new JPanel(new BorderLayout());
        logoArea.setBackground(SIDEBAR_BG);
        logoArea.setMaximumSize(new Dimension(210, 80));
        logoArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(40, 40, 60)),
                BorderFactory.createEmptyBorder(10, 0, 10, 0)
        ));
        JLabel gymLogo = new JLabel("💪 FitPro", SwingConstants.CENTER);
        gymLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gymLogo.setForeground(ORANGE);
        logoArea.add(gymLogo, BorderLayout.CENTER);
        sidebar.add(logoArea);

        sidebar.add(Box.createRigidArea(new Dimension(0, 16)));

        // Section label
        sidebar.add(sectionLabel("MAIN MENU"));

        // Nav buttons
        String[][] menuItems = {
            {"🏠", "Dashboard"},
            {"👥", "Members"},
            {"📋", "Plans"},
            {"✅", "Issue Membership"},
            {"💰", "Payment History"}
        };

        String[] cardKeys = {"Dashboard", "Members", "Plans", "Issue", "Payments"};

        for (int i = 0; i < menuItems.length; i++) {
            final String cardKey = cardKeys[i];
            JButton btn = createNavButton(menuItems[i][0], menuItems[i][1]);
            btn.addActionListener(e -> {
                cardLayout.show(mainContentPanel, cardKey);
                setActive(btn);
                if ("Dashboard".equals(cardKey))    dashboardPanel.refreshStats();
                if ("Members".equals(cardKey))      manageMembersPanel.refreshTable();
                if ("Plans".equals(cardKey))        managePlansPanel.refreshTable();
                if ("Issue".equals(cardKey))        issueMembershipPanel.refreshCombos();
                if ("Payments".equals(cardKey))     paymentHistoryPanel.refreshTable();
            });
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 4)));

            if (i == 0) {
                activeButton = btn;
                btn.setBackground(BTN_ACTIVE);
                btn.setForeground(ORANGE);
            }
        }

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(sectionLabel("ACCOUNT"));

        // Logout button
        JButton logoutBtn = createNavButton("🚪", "Logout");
        logoutBtn.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                    "Logout", JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                this.dispose();
            }
        });
        sidebar.add(logoutBtn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));

        add(sidebar, BorderLayout.WEST);
        add(mainContentPanel, BorderLayout.CENTER);
    }

    private JButton createNavButton(String icon, String text) {
        JButton btn = new JButton(icon + "  " + text);
        btn.setMaximumSize(new Dimension(210, 46));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(TEXT_WHITE);
        btn.setBackground(BTN_NORMAL);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(BTN_HOVER);
                    btn.setForeground(ORANGE);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (btn != activeButton) {
                    btn.setBackground(BTN_NORMAL);
                    btn.setForeground(TEXT_WHITE);
                }
            }
        });
        return btn;
    }

    private void setActive(JButton btn) {
        if (activeButton != null) {
            activeButton.setBackground(BTN_NORMAL);
            activeButton.setForeground(TEXT_WHITE);
        }
        btn.setBackground(BTN_ACTIVE);
        btn.setForeground(ORANGE);
        activeButton = btn;
    }

    private JLabel sectionLabel(String text) {
        JLabel lbl = new JLabel("  " + text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lbl.setForeground(new Color(80, 80, 100));
        lbl.setMaximumSize(new Dimension(210, 28));
        lbl.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        return lbl;
    }
}
