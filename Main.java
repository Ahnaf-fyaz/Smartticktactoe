import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}