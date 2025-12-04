import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library_game?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root"; // Change if needed
    private static final String PASS = "12345"; // Change if needed

    public DatabaseManager() {
        initializeDatabase();
    }

    private void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS progress (" +
                         "id INT PRIMARY KEY," +
                         "current_node VARCHAR(255) NOT NULL," +
                         "player_name VARCHAR(255))";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }

    public void saveProgress(String currentNode, String playerName) {
        String sql = "INSERT INTO progress (id, current_node, player_name) VALUES (1, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE current_node = VALUES(current_node), player_name = VALUES(player_name)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, currentNode);
            pstmt.setString(2, playerName);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving progress: " + e.getMessage());
        }
    }

    public String loadCurrentNode() {
        String sql = "SELECT current_node FROM progress WHERE id = 1";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getString("current_node");
            }
        } catch (SQLException e) {
            System.out.println("Error loading progress: " + e.getMessage());
        }
        return "start"; // Default to start if no save
    }

    public String loadPlayerName() {
        String sql = "SELECT player_name FROM progress WHERE id = 1";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getString("player_name");
            }
    } catch (SQLException e) {
        System.out.println("Error loading player name: " + e.getMessage());
    }
    return ""; // Default empty
    }

    public static boolean testConnection() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            System.out.println("MySQL connection successful!");
            return true;
        } catch (SQLException e) {
            System.out.println("MySQL connection failed: " + e.getMessage());
            return false;
        }
    }

    public static void resetProgress() {
        String sql = "INSERT INTO progress (id, current_node, player_name) VALUES (1, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE current_node = VALUES(current_node), player_name = VALUES(player_name)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "start");
            pstmt.setString(2, "Player");
            pstmt.executeUpdate();
            System.out.println("Progress reset to start.");
        } catch (SQLException e) {
            System.out.println("Error resetting progress: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        resetProgress();
    }
}
