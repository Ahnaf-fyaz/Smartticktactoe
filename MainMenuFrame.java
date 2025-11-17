import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuFrame extends JFrame {
    private User currentUser;
    private UserAuth userAuth;
    private LoginFrame loginFrame;
    
    public MainMenuFrame(User user, UserAuth auth, LoginFrame loginFrame) {
        this.currentUser = user;
        this.userAuth = auth;
        this.loginFrame = loginFrame;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Smart Tic Tac Toe - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Welcome message
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(welcomeLabel, gbc);
        
        // Stats
        JLabel statsLabel = new JLabel("Wins: " + currentUser.getWins() + " | Losses: " + currentUser.getLosses(), JLabel.CENTER);
        gbc.gridy = 1;
        panel.add(statsLabel, gbc);
        
        // Buttons
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        
        JButton soloBtn = new JButton("Solo Play (vs AI)");
        JButton multiBtn = new JButton("Local Multiplayer");
        JButton logoutBtn = new JButton("Logout");
        
        soloBtn.setPreferredSize(new Dimension(200, 40));
        multiBtn.setPreferredSize(new Dimension(200, 40));
        logoutBtn.setPreferredSize(new Dimension(200, 40));
        
        soloBtn.addActionListener(e -> {
            new GameFrame(currentUser, userAuth, this, true).setVisible(true);
            this.setVisible(false);
        });
        
        multiBtn.addActionListener(e -> {
            new GameFrame(currentUser, userAuth, this, false).setVisible(true);
            this.setVisible(false);
        });
        
        logoutBtn.addActionListener(e -> logout());
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(soloBtn, gbc);
        gbc.gridy = 3;
        panel.add(multiBtn, gbc);
        gbc.gridy = 4;
        panel.add(logoutBtn, gbc);
        
        add(panel);
    }
    
    private void logout() {
        userAuth.saveUser(currentUser);
        JOptionPane.showMessageDialog(this, "Logged out successfully!");
        loginFrame.showLogin();
        dispose();
    }
}