
public class GameState {
    private static String playerName = "Player";

    public static void setPlayerName(String name) {
        if (name == null || name.trim().isEmpty()) {
            playerName = "Player";
        } else {
            playerName = name.trim();
        }
    }

    public static String getPlayerName() {
        return playerName;
    }
}
