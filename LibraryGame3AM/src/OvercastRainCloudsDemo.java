import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Random;

public class OvercastRainCloudsDemo extends Application {

    private final int WIDTH = 800;
    private final int HEIGHT = 600;
    private final int NUM_RAINDROPS = 150;
    private final int NUM_CLOUDS = 5;
    private Random rand = new Random();

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();

        // Dark overcast gradient background
        Stop[] stops = new Stop[] { 
            new Stop(0, Color.DARKGRAY), 
            new Stop(1, Color.DIMGRAY) 
        };
        LinearGradient lg = new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE, stops);
        root.setBackground(new Background(new BackgroundFill(lg, null, null)));

        // Clouds
        for (int i = 0; i < NUM_CLOUDS; i++) {
            Ellipse cloud = new Ellipse(100 + rand.nextDouble() * 200, 50 + rand.nextDouble() * 50, 120, 60);
            cloud.setFill(Color.rgb(200, 200, 200, 0.5)); // light grey semi-transparent
            root.getChildren().add(cloud);

            TranslateTransition cloudAnim = new TranslateTransition(Duration.seconds(30 + rand.nextDouble() * 20), cloud);
            cloudAnim.setFromX(-200);
            cloudAnim.setToX(WIDTH + 200);
            cloudAnim.setCycleCount(Animation.INDEFINITE);
            cloudAnim.play();
        }

        // Raindrops
        for (int i = 0; i < NUM_RAINDROPS; i++) {
            Line drop = new Line(0, 0, 0, 10);
            drop.setStroke(Color.rgb(255, 255, 255, 0.7)); // white semi-transparent
            resetRaindrop(drop);
            root.getChildren().add(drop);

            TranslateTransition tt = new TranslateTransition(Duration.seconds(2 + rand.nextDouble() * 2), drop);
            tt.setFromY(-10);
            tt.setToY(HEIGHT + 10);
            tt.setCycleCount(Animation.INDEFINITE);
            tt.setDelay(Duration.seconds(rand.nextDouble() * 2));
            tt.setOnFinished(e -> resetRaindrop(drop));
            tt.play();
        }

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setTitle("Overcast Stormy Rain Demo");
        stage.setScene(scene);
        stage.show();
    }

    private void resetRaindrop(Line drop) {
        drop.setStartX(rand.nextDouble() * 800);
        drop.setEndX(drop.getStartX());
        drop.setStartY(-rand.nextDouble() * 600);
        drop.setEndY(drop.getStartY() + 10);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
