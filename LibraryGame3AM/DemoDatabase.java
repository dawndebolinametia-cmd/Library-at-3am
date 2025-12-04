public class DemoDatabase {
    public static void main(String[] args) {
        // Test connection
        boolean connected = DatabaseManager.testConnection();
        System.out.println("Connection test result: " + connected);

        if (connected) {
            // Create DatabaseManager instance to initialize table
            DatabaseManager db = new DatabaseManager();
            System.out.println("Database initialized with 'progress' table.");

            // Save some sample progress
            db.saveProgress("chapter1", "Player1");
            System.out.println("Saved progress: chapter1 for Player1");

            // Load and display progress
            String currentNode = db.loadCurrentNode();
            String playerName = db.loadPlayerName();
            System.out.println("Loaded progress: Node=" + currentNode + ", Player=" + playerName);

            // Save another progress
            db.saveProgress("start", "Player");
            System.out.println("Updated progress: start for Player");

            // Load again
            currentNode = db.loadCurrentNode();
            playerName = db.loadPlayerName();
            System.out.println("Loaded updated progress: Node=" + currentNode + ", Player=" + playerName);
        }
    }
}
