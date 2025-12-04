import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MainMenu extends StackPane {

    private Stage primaryStage;
    private GameController controller;

    public MainMenu(Stage primaryStage, GameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        initialize();
    }

    private void initialize() {
        // Background image
        ImageView bgImage = new ImageView();
        try {
            bgImage.setImage(new Image("file:assets/images/main_menu_bg.jpg"));
        } catch (Exception e) {
            System.out.println("Missing main menu bg, using placeholder");
            bgImage.setImage(new Image("file:assets/images/placeholder.jpg"));
        }
        bgImage.setFitWidth(800);
        bgImage.setFitHeight(600);
        bgImage.setPreserveRatio(false);

        // Subtle parallax animation
        TranslateTransition parallax = new TranslateTransition(Duration.seconds(10), bgImage);
        parallax.setByX(-50);
        parallax.setCycleCount(TranslateTransition.INDEFINITE);
        parallax.setAutoReverse(true);
        parallax.play();

        // Title
        Text title = new Text("The Library at 3 AM");
        title.getStyleClass().add("title");

        // Name input
        Text nameLabel = new Text("Enter your name:");
        nameLabel.getStyleClass().add("menu-text");
        TextField nameField = new TextField();
        nameField.setPromptText("Player");
        nameField.setMaxWidth(200);

        // Buttons
        Button startButton = new Button("Start");
        startButton.getStyleClass().add("menu-button");
        startButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            GameState.setPlayerName(name);
            controller.setPlayerName(name);
            controller.loadNode(controller.getCurrentNodeId());
        });

        Button exitButton = new Button("Exit");
        exitButton.getStyleClass().add("menu-button");
        exitButton.setOnAction(e -> System.exit(0));

        VBox menuBox = new VBox(20, title, nameLabel, nameField, startButton, exitButton);
        menuBox.setAlignment(Pos.CENTER);

        getChildren().addAll(bgImage, menuBox);
    }

    public Scene createScene() {
        return new Scene(this, 800, 600);
    }
}

