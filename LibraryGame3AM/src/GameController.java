import java.util.Arrays;

import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class GameController {
    private Stage primaryStage;
    private String currentNodeId;
    private MediaPlayer currentAudioPlayer;
    private DatabaseManager dbManager;
    private String playerName = "";

    public GameController(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.dbManager = new DatabaseManager();
        // Load saved progress
        this.currentNodeId = dbManager.loadCurrentNode();
        this.playerName = dbManager.loadPlayerName();
    }

    public void loadNode(String nodeId) {
        currentNodeId = nodeId;
        // Save progress to database
        dbManager.saveProgress(currentNodeId, playerName);

        StoryNode node = StoryData.getNode(nodeId);
        if (node == null) {
            System.out.println("Error: Missing node " + nodeId + ", loading placeholder");
            node = new StoryNode("error", "An error occurred. Returning to start.", "assets/images/placeholder.jpg", "assets/audio/placeholder.mp3", Arrays.asList(new StoryNode.Choice("Go to start", "start")), false, null, null);
        }

        if (node.isEnding()) {
            EndingPanel endingPanel = new EndingPanel(primaryStage, node);
            Scene scene = new Scene(endingPanel, 800, 600);
            scene.getStylesheets().add("styles.css");
            primaryStage.setScene(scene);
            stopAudio();
        } else {
            StoryPanel storyPanel = new StoryPanel(this, node);
            Scene scene = new Scene(storyPanel, 800, 600);
            scene.getStylesheets().add("styles.css");
            primaryStage.setScene(scene);
            playAudio(node.getAudioPath());
        }
    }

    public void playAudio(String audioPath) {
        stopAudio(); // Stop previous audio
        if (audioPath != null && !audioPath.isEmpty()) {
            try {
                java.io.File file = new java.io.File(audioPath);
                Media media = new Media(file.getAbsoluteFile().toURI().toString());
                currentAudioPlayer = new MediaPlayer(media);
                currentAudioPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                currentAudioPlayer.play();
            } catch (Exception e) {
                System.out.println("Missing audio: " + audioPath + ", using placeholder");
                try {
                    java.io.File file = new java.io.File("assets/audio/placeholder.mp3");
                    Media media = new Media(file.getAbsoluteFile().toURI().toString());
                    currentAudioPlayer = new MediaPlayer(media);
                    currentAudioPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                    currentAudioPlayer.play();
                } catch (Exception e2) {
                    System.out.println("Placeholder audio also missing");
                }
            }
        }
    }

    public void stopAudio() {
        if (currentAudioPlayer != null) {
            currentAudioPlayer.stop();
            currentAudioPlayer.dispose();
            currentAudioPlayer = null;
        }
    }

    public String getCurrentNodeId() {
        return currentNodeId != null ? currentNodeId : "start";
    }

    public void setPlayerName(String name) {
        // Check if this is a different player (new game)
        String oldName = this.playerName;
        this.playerName = name;
        GameData.playerName = name;

        // If the name changed, reset progress to start a new game
        if (oldName != null && !oldName.equals(name)) {
            this.currentNodeId = "start";
            dbManager.saveProgress("start", name);
        } else {
            dbManager.saveProgress(currentNodeId, playerName);
        }
    }

    public void goToMainMenu() {
        stopAudio();
        MainMenu mainMenu = new MainMenu(primaryStage, this);
        Scene scene = mainMenu.createScene();
        scene.getStylesheets().add("styles.css");
        primaryStage.setScene(scene);
    }
}
