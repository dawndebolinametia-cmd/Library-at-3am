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

        // ====================================================
        // Pan in animation for all scenes
        // ====================================================
        TranslateTransition panIn = new TranslateTransition(Duration.seconds(1.5), bgImage);
        panIn.setFromX(-100);
        panIn.setToX(0);
        panIn.setInterpolator(Interpolator.EASE_OUT);
        panIn.play();

        // ====================================================
        // Scene-specific animations
        // ====================================================
        switch (node.getId()) {
            case "start":
                FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), bgImage);
                fadeIn.setFromValue(0.5);
                fadeIn.setToValue(1.0);
                fadeIn.play();
                break;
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
            case "rare_room":
                ScaleTransition scale = new ScaleTransition(Duration.seconds(3), bgImage);
                scale.setToX(1.05);
                scale.setToY(1.05);
                scale.setCycleCount(ScaleTransition.INDEFINITE);
                scale.setAutoReverse(true);
                scale.play();
                break;
            case "hidden_door":
                RotateTransition rotate = new RotateTransition(Duration.seconds(5), bgImage);
                rotate.setByAngle(2);
                rotate.setCycleCount(RotateTransition.INDEFINITE);
                rotate.setAutoReverse(true);
                rotate.play();
                // Add flicker
                Random randomHidden = new Random();
                AnimationTimer flickerHidden = new AnimationTimer() {
                    private int frameCount = 0;
                    @Override
                    public void handle(long now) {
                        frameCount++;
                        if (frameCount % 30 == 0) {
                            bgImage.setOpacity(0.7 + randomHidden.nextDouble() * 0.3);
                        }
                    }
                };
                flickerHidden.start();
                break;
            case "press_palm":
                // Add flicker
                Random randomPress = new Random();
                AnimationTimer flickerPress = new AnimationTimer() {
                    private int frameCount = 0;
                    @Override
                    public void handle(long now) {
                        frameCount++;
                        if (frameCount % 30 == 0) {
                            bgImage.setOpacity(0.7 + randomPress.nextDouble() * 0.3);
                        }
                    }
                };
                flickerPress.start();
                break;
            case "leave_quiet":
                // Add flicker for main_desk_book scene
                Random randomLeave = new Random();
                AnimationTimer flickerLeave = new AnimationTimer() {
                    private int frameCount = 0;
                    @Override
                    public void handle(long now) {
                        frameCount++;
                        if (frameCount % 30 == 0) {
                            bgImage.setOpacity(0.7 + randomLeave.nextDouble() * 0.3);
                        }
                    }
                };
                flickerLeave.start();
                break;
            default:
                // Default subtle animation
                FadeTransition defaultFade = new FadeTransition(Duration.seconds(1), bgImage);
                defaultFade.setFromValue(0.8);
                defaultFade.setToValue(1.0);
                defaultFade.play();
                break;
        }

        // ====================================================
        // Determine text color manually using exact .jpg filenames
        // ====================================================
        String filename = bgImg.getUrl().replace("file:", "");

        List<String> whiteTextImages = List.of(
            "bad_end.jpg", "catalog_screen.jpg", "desk_terminal.jpg", "good_end.jpg",
            "library_main.jpg", "main_desk.jpg", "mysterious_end.jpg", "rain_escape.jpg",
            "rare_room.jpg", "smudged_page.jpg", "stairs_shadow.jpg"
        );

        List<String> blackTextImages = List.of(
            "hidden_door.jpg"
        );

        String textColor;

        if (whiteTextImages.stream().anyMatch(filename::contains)) {
            textColor = "#FFFFFF";
        } else if (blackTextImages.stream().anyMatch(filename::contains)) {
            textColor = "#000000";
        } else {
            textColor = "#FFFFFF"; // default fallback
        }

        // ====================================================
        // Story text and safe margins
        // ====================================================
        textFlow = new TextFlow();
        textFlow.setPadding(new Insets(20));
        textFlow.getStyleClass().add("story-text");

        // ====================================================
        // Choice buttons
        // ====================================================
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

        // Fade in panel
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
                charText.setFill(Paint.valueOf(textColor)); // FORCE text color
                charText.setStyle("-fx-font-weight: bold;");
                textFlow.getChildren().add(charText);
                charIndex++;
                // Play keyboard click sound for each character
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
            player.setVolume(0.3); // Lower volume for subtle effect
            player.play();
        } catch (Exception e) {
            // Silently fail if audio file is missing
        }
    }

    private Button createChoiceButton(String label, String nextNodeId, String textColor) {
        Button button = new Button(label);
        button.setTextFill(Paint.valueOf(textColor)); // text color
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
}
