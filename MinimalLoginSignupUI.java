package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;

public class MinimalLoginSignupUI extends JFrame {

    private JTextField loginEmailField;
    private JPasswordField loginPasswordField;

    private JTextField signupEmailField;
    private JPasswordField signupPasswordField, signupConfirmField;

    private JPanel signupPanel; // hidden at start
    private HashMap<String, String> users = new HashMap<>();

    public MinimalLoginSignupUI() {
        setTitle("Library System");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        /// Tea pink background
JPanel background = new JPanel();
background.setBackground(new Color(255, 182, 193)); // tea pink (light pink)
background.setLayout(new GridBagLayout()); // center main panel
add(background);

        // ===== Main Panel =====
        JPanel mainPanel = new JPanel();
        mainPanel.setPreferredSize(new Dimension(320, 350));
        mainPanel.setBackground(new Color(255, 255, 255, 220));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("Library System");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createVerticalStrut(20));

        // ===== LOGIN =====
        loginEmailField = createField(mainPanel, "Email");
        loginPasswordField = createPasswordField(mainPanel, "Password");

        JButton loginButton = createButton("Login", new Color(255, 105, 180));
        loginButton.addActionListener(e -> handleLogin());
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(loginButton);

        mainPanel.add(Box.createVerticalStrut(10));

        // Sign Up Label (clickable)
        JLabel signUpLink = new JLabel("Don't have an account? Sign Up");
        signUpLink.setForeground(Color.PINK.darker());
        signUpLink.setAlignmentX(Component.CENTER_ALIGNMENT);
        signUpLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainPanel.add(signUpLink);

        // ===== SIGNUP PANEL (Hidden at start) =====
        signupPanel = new JPanel();
        signupPanel.setOpaque(false);
        signupPanel.setLayout(new BoxLayout(signupPanel, BoxLayout.Y_AXIS));
        signupPanel.setVisible(false);

        signupEmailField = createField(signupPanel, "Email");
        signupPasswordField = createPasswordField(signupPanel, "Password");
        signupConfirmField = createPasswordField(signupPanel, "Confirm Password");

        JButton signupButton = createButton("Sign Up", new Color(0, 149, 246));
        signupButton.addActionListener(e -> handleSignup());
        signupPanel.add(signupButton);

        mainPanel.add(signupPanel);

        // ===== Show signup on click =====
        signUpLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                signupPanel.setVisible(true);
                MinimalLoginSignupUI.this.revalidate(); // refresh layout
            }
        });

        background.add(mainPanel);
    }

    private JTextField createField(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(label);
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(250, 30));
        panel.add(field);
        panel.add(Box.createVerticalStrut(10));
        return field;
    }

    private JPasswordField createPasswordField(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(label);
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(250, 30));
        panel.add(field);
        panel.add(Box.createVerticalStrut(10));
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(250, 35));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    private void handleLogin() {
        String email = loginEmailField.getText();
        String password = new String(loginPasswordField.getPassword());

        if (users.containsKey(email) && users.get(email).equals(password)) {
            JOptionPane.showMessageDialog(this, "Login Successful");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Email or Password");
        }
    }

    private void handleSignup() {
        String email = signupEmailField.getText();
        String password = new String(signupPasswordField.getPassword());
        String confirm = new String(signupConfirmField.getPassword());

        if (email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match");
            return;
        }

        if (users.containsKey(email)) {
            JOptionPane.showMessageDialog(this, "Email already registered");
            return;
        }

        users.put(email, password);
        JOptionPane.showMessageDialog(this, "Sign Up Successful! You can now login.");

        signupEmailField.setText("");
        signupPasswordField.setText("");
        signupConfirmField.setText("");
        signupPanel.setVisible(false); // hide signup after successful sign up
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MinimalLoginSignupUI().setVisible(true));
    }
}