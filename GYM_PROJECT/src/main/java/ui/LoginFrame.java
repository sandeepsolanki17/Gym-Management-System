package ui;

import services.AuthService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private AuthService authService;

    // Gym color palette
    private static final Color BG_DARK     = new Color(18, 18, 28);
    private static final Color CARD_BG     = new Color(28, 28, 42);
    private static final Color ORANGE      = new Color(255, 140, 0);
    private static final Color TEXT_WHITE  = new Color(230, 230, 230);
    private static final Color TEXT_GRAY   = new Color(140, 140, 160);

    public LoginFrame() {
        authService = new AuthService();
        setTitle("FitPro Gym - Login");
        setSize(440, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_DARK);
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        getContentPane().setBackground(BG_DARK);

        // Card panel
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ORANGE, 2, true),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;

        // --- Gym Icon / Title ---
        JLabel iconLabel = new JLabel("🏋", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(iconLabel, gbc);

        JLabel titleLabel = new JLabel("FitPro Gym Manager", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(ORANGE);
        gbc.gridy = 1;
        card.add(titleLabel, gbc);

        JLabel subLabel = new JLabel("Admin Portal — Sign In", SwingConstants.CENTER);
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subLabel.setForeground(TEXT_GRAY);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 8, 20, 8);
        card.add(subLabel, gbc);

        // --- Username ---
        gbc.insets = new Insets(8, 8, 4, 8);
        gbc.gridwidth = 1;
        JLabel userLabel = new JLabel("Username");
        userLabel.setForeground(TEXT_GRAY);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 3;
        card.add(userLabel, gbc);

        userField = new JTextField(16);
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleField(userField);
        gbc.gridx = 1;
        card.add(userField, gbc);

        // --- Password ---
        gbc.gridy = 4;
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(TEXT_GRAY);
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        gbc.gridx = 0;
        card.add(passLabel, gbc);

        passField = new JPasswordField(16);
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleField(passField);
        gbc.gridx = 1;
        card.add(passField, gbc);

        // --- Login Button ---
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 8, 8);
        JButton loginBtn = new JButton("SIGN IN");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginBtn.setBackground(ORANGE);
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setPreferredSize(new Dimension(200, 42));
        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                loginBtn.setBackground(new Color(255, 165, 40));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                loginBtn.setBackground(ORANGE);
            }
        });
        card.add(loginBtn, gbc);

        // --- Hint ---
        gbc.gridy = 6;
        gbc.insets = new Insets(4, 8, 0, 8);
        JLabel hintLabel = new JLabel("Default: admin / admin123", SwingConstants.CENTER);
        hintLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hintLabel.setForeground(TEXT_GRAY);
        card.add(hintLabel, gbc);

        loginBtn.addActionListener(this::handleLogin);
        getRootPane().setDefaultButton(loginBtn);

        add(card);
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(38, 38, 55));
        field.setForeground(TEXT_WHITE);
        field.setCaretColor(ORANGE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 110)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }

    private void handleLogin(ActionEvent e) {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (authService.login(username, password)) {
            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials. Please try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
