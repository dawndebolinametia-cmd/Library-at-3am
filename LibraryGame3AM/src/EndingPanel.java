import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class EndingPanel extends StackPane {
    private Stage primaryStage;
    private StoryNode node;

    public EndingPanel(Stage primaryStage, StoryNode node) {
        this.primaryStage = primaryStage;
        this.node = node;
        initialize();
    }

    private void initialize() {
        // Background image - make it responsive
        ImageView bgImage = new ImageView();
        try {
            bgImage.setImage(new Image("file:" + node.getImagePath()));
        } catch (Exception e) {
            System.out.println("Missing image: " + node.getImagePath() + ", using placeholder");
            bgImage.setImage(new Image("file:assets/images/placeholder.jpg"));
        }
        // Make image scale to fit the entire screen
        bgImage.fitWidthProperty().bind(widthProperty());
        bgImage.fitHeightProperty().bind(heightProperty());
        bgImage.setPreserveRatio(false);

        // Ending text
        Text endingTypeText = new Text(node.getEndingType() + " ENDING");
        endingTypeText.getStyleClass().add("ending-type");

        Text endingText = new Text(node.getEndingText());
        endingText.getStyleClass().add("ending-text");
        // Make text wrap and be responsive
        endingText.wrappingWidthProperty().bind(widthProperty().subtract(100));

        // Buttons
        Button restartButton = new Button("Restart");
        restartButton.getStyleClass().add("ending-button");
        restartButton.setOnAction(e -> {
            GameController controller = new GameController(primaryStage);
            controller.goToMainMenu();
        });

        Button exitButton = new Button("Exit");
        exitButton.getStyleClass().add("ending-button");
        exitButton.setOnAction(e -> System.exit(0));

        VBox content = new VBox(20, endingTypeText, endingText, restartButton, exitButton);
        content.setAlignment(Pos.CENTER);
        content.getStyleClass().add("ending-content");
        // Make content responsive with padding
        content.prefWidthProperty().bind(widthProperty().subtract(40));
        content.prefHeightProperty().bind(heightProperty().subtract(40));

        getChildren().addAll(bgImage, content);
    }
}
