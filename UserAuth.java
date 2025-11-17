import java.io.*;
import java.util.*;

public class UserAuth {
    private static final String USER_FOLDER = "users";
    
    public UserAuth() {
        ensureUserFolder();
    }
    
    private void ensureUserFolder() {
        File folder = new File(USER_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    public User login(String username, String password) {
        File userFile = new File(USER_FOLDER + "/" + username + ".txt");
        if (!userFile.exists()) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String line;
            String storedPassword = null;
            int wins = 0;
            int losses = 0;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("password=")) {
                    storedPassword = line.split("=")[1];
                } else if (line.startsWith("wins=")) {
                    wins = Integer.parseInt(line.split("=")[1]);
                } else if (line.startsWith("losses=")) {
                    losses = Integer.parseInt(line.split("=")[1]);
                }
            }

            if (storedPassword != null && storedPassword.equals(password)) {
                return new User(username, password, wins, losses);
            }
        } catch (IOException e) {
            System.out.println("Error reading user file.");
        } catch (NumberFormatException e) {
            System.out.println("Error parsing wins/losses.");
        }
        return null;
    }

    public boolean register(String fullName, String email, String username, String password) {
        File userFile = new File(USER_FOLDER + "/" + username + ".txt");
        if (userFile.exists()) {
            return false;
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(userFile))) {
            writer.println("fullName=" + fullName);
            writer.println("email=" + email);
            writer.println("username=" + username);
            writer.println("password=" + password);
            writer.println("wins=0");
            writer.println("losses=0");
            return true;
        } catch (IOException e) {
            System.out.println("Error creating user file.");
            return false;
        }
    }

    public void saveUser(User user) {
        File userFile = new File(USER_FOLDER + "/" + user.getUsername() + ".txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            // Read existing user data to preserve name and email
            String fullName = "";
            String email = "";
            String line;
            
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("fullName=")) {
                    fullName = line.split("=")[1];
                } else if (line.startsWith("email=")) {
                    email = line.split("=")[1];
                }
            }
            
            // Write back all data with updated stats
            try (PrintWriter writer = new PrintWriter(new FileWriter(userFile))) {
                writer.println("fullName=" + fullName);
                writer.println("email=" + email);
                writer.println("username=" + user.getUsername());
                writer.println("password=" + user.getPassword());
                writer.println("wins=" + user.getWins());
                writer.println("losses=" + user.getLosses());
            }
        } catch (IOException e) {
            System.out.println("Error saving user data.");
        }
    }
}