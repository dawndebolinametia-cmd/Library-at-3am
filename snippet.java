
// Main.java
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Print README to console
        System.out.println("=== Interactive Horror Story Game: The Library at 3 AM ===");
        System.out.println("README:");
        System.out.println("This is a JavaFX application requiring Java 11+ and JavaFX SDK.");
        System.out.println("To run:");
        System.out.println("1. Compile: javac -cp . --module-path <path-to-javafx-lib> --add-modules javafx.controls,javafx.media Main.java");
        System.out.println("   Replace <path-to-javafx-lib> with the path to your JavaFX SDK lib folder (e.g., C:\\javafx-sdk-11.0.2\\lib).");
        System.out.println("2. Run: java --module-path <path-to-javafx-lib> --add-modules javafx.controls,javafx.media Main");
        System.out.println("");
        System.out.println("Assets: Place the following files in the assets/ directory:");
        System.out.println("Images (assets/images/):");
        System.out.println("- main_menu_bg.jpg");
        System.out.println("- library_main.jpg");
        System.out.println("- stairs_shadow.jpg");
        System.out.println("- rare_room.jpg");
        System.out.println("- desk_terminal.jpg");
        System.out.println("- catalog_screen.jpg");
        System.out.println("- smudged_page.jpg");
        System.out.println("- main_desk_book.jpg");
        System.out.println("- rain_escape.jpg");
        System.out.println("- hidden_door.jpg");
        System.out.println("- good_end.jpg");
        System.out.println("- bad_end.jpg");
        System.out.println("- mysterious_end.jpg");
        System.out.println("- button_default.png");
        System.out.println("- button_hover.png");
        System.out.println("- placeholder.jpg (already provided)");
        System.out.println("");
        System.out.println("Audio (assets/audio/):");
        System.out.println("- rain_distant.mp3");
        System.out.println("- whisper_loop.mp3");
        System.out.println("- footsteps_soft.mp3");
        System.out.println("- keyboard_clicks.mp3");
        System.out.println("- low_drone.mp3");
        System.out.println("- warm_chime.mp3");
        System.out.println("- sudden_rain.mp3");
        System.out.println("- ambience_brew.mp3");
        System.out.println("- placeholder.mp3 (already provided)");
        System.out.println("");
        System.out.println("Database: Requires MySQL running on localhost:3306 with database 'library_game'.");
        System.out.println("Create database: CREATE DATABASE library_game;");
        System.out.println("Table will be auto-created on first run.");
        System.out.println("If assets are missing, placeholders will be used. Search for images on Unsplash/Pexels with the descriptions provided in the code comments.");
        System.out.println("=== End README ===");
        System.out.println("");

        // Start with MainMenu
        GameController controller = new GameController(primaryStage);
        MainMenu mainMenu = new MainMenu(primaryStage, controller);
        Scene scene = mainMenu.createScene();
        scene.getStylesheets().add("styles.css");
        primaryStage.setTitle("The Library at 3 AM");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

// GameController.java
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

// DatabaseManager.java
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

// StoryPanel.java (partial, due to length)
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

import java.io.File;
import java.util.List;
import java.util.Random;

public class StoryPanel extends StackPane {

    private GameController controller;
    private StoryNode node;
    private TextFlow textFlow;
    private VBox choiceBox;
    private int charIndex = 0;
    private Timeline typewriterTimeline;
    private ImageView bgImage;

    public StoryPanel(GameController controller, StoryNode node) {
        this.controller = controller;
        this.node = node;
        this.getStyleClass().add("root");
        initialize();
    }

    private void initialize() {
        bgImage = new ImageView();
        List<String> imagePaths = node.getImagePaths();
        Image bgImg = null;

        // Load background image
        try {
            if (imagePaths != null && !imagePaths.isEmpty()) {
                bgImg = new Image("file:" + imagePaths.get(0));
            } else {
                bgImg = new Image("file:" + node.getImagePath());
            }
        } catch (Exception e) {
            bgImg = new Image("file:assets/images/placeholder.jpg");
            System.out.println("Missing image, using placeholder");
        }
        setupBgImage(bgImg);

        // Pan in animation
        TranslateTransition panIn = new TranslateTransition(Duration.seconds(1.5), bgImage);
        panIn.setFromX(-100);
        panIn.setToX(0);
        panIn.setInterpolator(Interpolator.EASE_OUT);
        panIn.play();

        // Scene-specific animations (e.g., flicker for horror effect)
        switch (node.getId()) {
            case "stair_choice":
                Random random = new Random();
                AnimationTimer flickerTimer = new AnimationTimer() {
                    private int frameCount = 0;
                    @Override
                    public void handle(long now) {
                        frameCount++;
                        if (frameCount % 30 == 0) {
                            bgImage.setOpacity(0.7 + random.nextDouble() * 0.3);
                        }
                    }
                };
                flickerTimer.start();
                break;
            // Other cases omitted for brevity
        }

        // Text color determination
        String filename = bgImg.getUrl().replace("file:", "");
        String textColor = "#FFFFFF"; // Default
        if (filename.contains("hidden_door.jpg")) {
            textColor = "#000000";
        }

        // Story text
        textFlow = new TextFlow();
        textFlow.setPadding(new Insets(20));
        textFlow.getStyleClass().add("story-text");

        // Choice buttons
        choiceBox = new VBox(10);
        choiceBox.setAlignment(Pos.CENTER);
        if (node.getChoices() != null) {
            for (StoryNode.Choice choice : node.getChoices()) {
                Button button = createChoiceButton(choice.getLabel(), choice.getNextNodeId(), textColor);
                choiceBox.getChildren().add(button);
            }
        }

        VBox overlay = new VBox(20, textFlow, choiceBox);
        overlay.setAlignment(Pos.CENTER);
        overlay.setPadding(new Insets(20));
        overlay.getStyleClass().add("overlay");

        getChildren().addAll(bgImage, overlay);

        // Fade in
        FadeTransition fadeInPanel = new FadeTransition(Duration.millis(500), this);
        fadeInPanel.setFromValue(0.0);
        fadeInPanel.setToValue(1.0);
        fadeInPanel.play();

        // Start typewriter
        startTypewriter(textColor);
    }

    private void setupBgImage(Image bgImg) {
        bgImage.setImage(bgImg);
        bgImage.setFitWidth(800);
        bgImage.setFitHeight(600);
        bgImage.setPreserveRatio(false);
    }

    private void startTypewriter(String textColor) {
        String fullText = node.getText().replace("[PLAYER_NAME]", GameState.getPlayerName());
        textFlow.getChildren().clear();
        charIndex = 0;
        typewriterTimeline = new Timeline();
        typewriterTimeline.getKeyFrames().add(new KeyFrame(Duration.millis(50), e -> {
            if (charIndex < fullText.length()) {
                Text charText = new Text(String.valueOf(fullText.charAt(charIndex)));
                charText.setFill(Paint.valueOf(textColor));
                charText.setStyle("-fx-font-weight: bold;");
                textFlow.getChildren().add(charText);
                charIndex++;
                playKeyboardSound();
            } else {
                typewriterTimeline.stop();
                choiceBox.setVisible(true);
            }

        }));
        typewriterTimeline.setCycleCount(Timeline.INDEFINITE);
        choiceBox.setVisible(false);
        typewriterTimeline.play();
    }

    private void playKeyboardSound() {
        try {
            Media keyboardSound = new Media(new File("assets/audio/keyboard_clicks.mp3").toURI().toString());
            MediaPlayer player = new MediaPlayer(keyboardSound);
            player.setVolume(0.3);
            player.play();
        } catch (Exception e) {
            // Silently fail
        }
    }

    private Button createChoiceButton(String label, String nextNodeId, String textColor) {
        Button button = new Button(label);
        button.setTextFill(Paint.valueOf(textColor));
        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: " + textColor + ";" +
            "-fx-border-width: 2px;" +
            "-fx-border-radius: 5px;" +
            "-fx-padding: 8px 16px;" +
            "-fx-font-weight: bold;"
        );
        button.setOnAction(e -> controller.loadNode(nextNodeId));
        return button;
    }




                                             












