import java.io.Serializable;

public class User implements Serializable {
    private String username;
    private String password;
    private int wins;
    private int losses;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.wins = 0;
        this.losses = 0;
    }

    public User(String username, String password, int wins, int losses) {
        this.username = username;
        this.password = password;
        this.wins = wins;
        this.losses = losses;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }

    public void addWin() { wins++; }
    public void addLoss() { losses++; }

    @Override
    public String toString() {
        return username + "," + password + "," + wins + "," + losses;
    }

    public static User fromString(String line) {
        String[] data = line.split(",");
        if (data.length == 4) {
            User u = new User(data[0], data[1]);
            u.wins = Integer.parseInt(data[2]);
            u.losses = Integer.parseInt(data[3]);
            return u;
        }
        return null;
    }
}