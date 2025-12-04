
    import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class MainMenuController {

    @FXML
    private TextField nameInput;

    @FXML
    private Button startButton;

    private GameController controller;

    public MainMenuController(GameController controller) {
        this.controller = controller;
    }

    @FXML
    public void initialize() {
        startButton.setOnAction(e -> {
            GameState.setPlayerName(nameInput.getText());
            controller.loadNode("start"); // "start" = ID of your first story node
        });
    }
}
