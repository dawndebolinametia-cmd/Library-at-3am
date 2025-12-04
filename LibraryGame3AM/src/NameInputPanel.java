
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class NameInputPanel extends VBox {

    public NameInputPanel(Stage stage, GameController controller) {
        setAlignment(Pos.CENTER);
        setSpacing(20);

        Text prompt = new Text("Enter your name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Player");

        Button startButton = new Button("Start Game");
        startButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            controller.setPlayerName(name);   // Save name
            controller.loadNode(controller.getCurrentNodeId()); // Load first story node
        });

        getChildren().addAll(prompt, nameField, startButton);
    }

    public Scene createScene(Stage stage, GameController controller) {
        return new Scene(this, 800, 600);
    }
}
