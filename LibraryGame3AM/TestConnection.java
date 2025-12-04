public class TestConnection {
    public static void main(String[] args) {
        boolean connected = DatabaseManager.testConnection();
        System.out.println("Connection test result: " + connected);
    }
}
