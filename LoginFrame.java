import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private UserAuth userAuth;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JTextField loginUsername, regFullName, regEmail, regUsername;
    private JPasswordField loginPassword, regPassword;
    
    public LoginFrame() {
        userAuth = new UserAuth();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Smart Tic Tac Toe - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRegisterPanel(), "REGISTER");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Welcome to Smart Tic Tac Toe", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        loginUsername = new JTextField(15);
        panel.add(loginUsername, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        loginPassword = new JPasswordField(15);
        panel.add(loginPassword, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton exitBtn = new JButton("Exit");
        
        loginBtn.addActionListener(e -> attemptLogin());
        registerBtn.addActionListener(e -> cardLayout.show(mainPanel, "REGISTER"));
        exitBtn.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);
        buttonPanel.add(exitBtn);
        
        panel.add(buttonPanel, gbc);
        
        // Enter key support for login
        loginPassword.addActionListener(e -> attemptLogin());
        
        return panel;
    }
    
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Create New Account", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, gbc);
        
        gbc.gridwidth = 1;
        
        // Full Name
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        regFullName = new JTextField(15);
        panel.add(regFullName, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        regEmail = new JTextField(15);
        panel.add(regEmail, gbc);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        regUsername = new JTextField(15);
        panel.add(regUsername, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        regPassword = new JPasswordField(15);
        panel.add(regPassword, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton registerBtn = new JButton("Create Account");
        JButton backBtn = new JButton("Back to Login");
        JButton exitBtn = new JButton("Exit");
        
        registerBtn.addActionListener(e -> attemptRegistration());
        backBtn.addActionListener(e -> {
            clearRegistrationForm();
            cardLayout.show(mainPanel, "LOGIN");
        });
        exitBtn.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(registerBtn);
        buttonPanel.add(backBtn);
        buttonPanel.add(exitBtn);
        
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private void attemptLogin() {
        String username = loginUsername.getText().trim();
        String password = new String(loginPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        User user = userAuth.login(username, password);
        if (user != null) {
            clearLoginForm();
            new MainMenuFrame(user, userAuth, this).setVisible(true);
            this.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void attemptRegistration() {
        String fullName = regFullName.getText().trim();
        String email = regEmail.getText().trim();
        String username = regUsername.getText().trim();
        String password = new String(regPassword.getPassword());
        
        if (fullName.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (userAuth.register(fullName, email, username, password)) {
            JOptionPane.showMessageDialog(this, "Account created successfully! Please log in.");
            clearRegistrationForm();
            cardLayout.show(mainPanel, "LOGIN");
        } else {
            JOptionPane.showMessageDialog(this, "Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearLoginForm() {
        loginUsername.setText("");
        loginPassword.setText("");
    }
    
    private void clearRegistrationForm() {
        regFullName.setText("");
        regEmail.setText("");
        regUsername.setText("");
        regPassword.setText("");
    }
    
    public void showLogin() {
        clearLoginForm();
        setVisible(true);
    }
}