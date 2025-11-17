import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameFrame extends JFrame {
    private User currentUser;
    private UserAuth userAuth;
    private MainMenuFrame mainMenu;
    private boolean vsAI;
    
    private Board board;
    private AI ai;
    private char playerSymbol = 'X';
    private char currentPlayer = 'X';
    private boolean gameActive = true;
    
    private JButton[][] buttons = new JButton[3][3];
    private JLabel statusLabel;
    private JPanel boardPanel;
    
    public GameFrame(User user, UserAuth auth, MainMenuFrame menu, boolean vsAI) {
        this.currentUser = user;
        this.userAuth = auth;
        this.mainMenu = menu;
        this.vsAI = vsAI;
        this.board = new Board();
        if (vsAI) {
            this.ai = new AI(board);
            chooseSymbol();
        } else {
            initializeGameUI();
        }
    }
    
    private void chooseSymbol() {
        Object[] options = {"X", "O"};
        int choice = JOptionPane.showOptionDialog(this,
            "Choose your symbol:",
            "Symbol Selection",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
        if (choice == 0) {
            playerSymbol = 'X';
        } else if (choice == 1) {
            playerSymbol = 'O';
        } else {
            // If canceled, default to X
            playerSymbol = 'X';
        }
        
        initializeGameUI();
        
        // If player is O and vs AI, let AI make first move
        if (vsAI && playerSymbol == 'O') {
            makeAIMove();
        }
    }
    
    private void initializeGameUI() {
        setTitle("Tic Tac Toe - " + (vsAI ? "VS AI" : "Multiplayer"));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Status label
        statusLabel = new JLabel("Player " + currentPlayer + "'s Turn", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(statusLabel, BorderLayout.NORTH);
        
        // Game board
        boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        initializeBoard();
        mainPanel.add(boardPanel, BorderLayout.CENTER);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton menuBtn = new JButton("Main Menu");
        JButton restartBtn = new JButton("Play Again");
        
        menuBtn.addActionListener(e -> returnToMenu());
        restartBtn.addActionListener(e -> restartGame());
        
        controlPanel.add(menuBtn);
        controlPanel.add(restartBtn);
        
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton button = new JButton();
                button.setFont(new Font("Arial", Font.BOLD, 40));
                button.setFocusPainted(false);
                button.setBackground(Color.WHITE);
                
                final int row = i;
                final int col = j;
                
                button.addActionListener(e -> handleMove(row, col));
                
                buttons[i][j] = button;
                boardPanel.add(button);
            }
        }
    }
    
    private void handleMove(int row, int col) {
        if (!gameActive || !board.isEmpty(row, col)) {
            return;
        }
        
        // Player's move
        board.place(row, col, currentPlayer);
        buttons[row][col].setText(String.valueOf(currentPlayer));
        buttons[row][col].setEnabled(false);
        
        // Check game status
        char result = board.checkWinner(playerSymbol, (playerSymbol == 'X') ? 'O' : 'X');
        if (result != ' ') {
            endGame(result);
            return;
        }
        
        if (vsAI) {
            // AI's turn
            currentPlayer = (playerSymbol == 'X') ? 'O' : 'X';
            updateStatus();
            makeAIMove();
        } else {
            // Switch to other player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            updateStatus();
        }
    }
    
    private void makeAIMove() {
        if (!gameActive) return;
        
        // Small delay for AI move to feel natural
        Timer timer = new Timer(500, e -> {
            int[] move = ai.findBestMove(playerSymbol, (playerSymbol == 'X') ? 'O' : 'X');
            if (move != null && board.isEmpty(move[0], move[1])) {
                board.place(move[0], move[1], (playerSymbol == 'X') ? 'O' : 'X');
                buttons[move[0]][move[1]].setText(String.valueOf((playerSymbol == 'X') ? 'O' : 'X'));
                buttons[move[0]][move[1]].setEnabled(false);
                
                char result = board.checkWinner('X', 'O');
                if (result != ' ') {
                    endGame(result);
                } else {
                    currentPlayer = playerSymbol;
                    updateStatus();
                }
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    private void endGame(char result) {
        gameActive = false;
        disableAllButtons();
        
        String message;
        if (result == 'D') {
            message = "It's a Draw!";
        } else if (vsAI) {
            if (result == playerSymbol) {
                message = "You Win!";
                currentUser.addWin();
            } else {
                message = "AI Wins!";
                currentUser.addLoss();
            }
            userAuth.saveUser(currentUser);
        } else {
            message = "Player " + result + " wins!";
        }
        
        statusLabel.setText(message);
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateStatus() {
        if (vsAI) {
            statusLabel.setText(currentPlayer == playerSymbol ? "Your Turn" : "AI's Turn");
        } else {
            statusLabel.setText("Player " + currentPlayer + "'s Turn");
        }
    }
    
    private void disableAllButtons() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }
    
    private void enableAllButtons() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(true);
                buttons[i][j].setText("");
            }
        }
    }
    
    private void restartGame() {
        board = new Board();
        if (vsAI) {
            ai = new AI(board);
        }
        gameActive = true;
        currentPlayer = 'X';
        enableAllButtons();
        updateStatus();
        
        // If vs AI and player is O, let AI start
        if (vsAI && playerSymbol == 'O') {
            makeAIMove();
        }
    }
    
    private void returnToMenu() {
        userAuth.saveUser(currentUser);
        mainMenu.setVisible(true);
        dispose();
    }
}