import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.media.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.File;
import java.util.Random;

public class HorrorFX extends Application {
    private final int WIDTH = 800;
    private final int HEIGHT = 600;
    private final int NUM_RAINDROPS = 150;
    private Random rand = new Random();

    @Override
    public void start(Stage stage) {
        // Root group
        Group root = new Group();

        // Background image
        Image bgImage = new Image(new File("assets/images/placeholder.jpg").toURI().toString());
        ImageView bgView = new ImageView(bgImage);
        bgView.setFitWidth(WIDTH);
        bgView.setFitHeight(HEIGHT);
        root.getChildren().add(bgView);

        // Raindrops
        for (int i = 0; i < NUM_RAINDROPS; i++) {
            Line drop = new Line(0, 0, 0, 10);
            drop.setStroke(Color.LIGHTBLUE);
            drop.setOpacity(0.5);
            resetRaindrop(drop);
            root.getChildren().add(drop);

            // Animation for each drop
            TranslateTransition tt = new TranslateTransition(Duration.seconds(2 + rand.nextDouble()*2), drop);
            tt.setFromY(-10);
            tt.setToY(HEIGHT + 10);
            tt.setCycleCount(Animation.INDEFINITE);
            tt.setDelay(Duration.seconds(rand.nextDouble()*2));
            tt.setOnFinished(e -> resetRaindrop(drop));
            tt.play();
        }

        // Ambient sound
        try {
            Media rainSound = new Media(new File("assets/audio/placeholder.mp3").toURI().toString());
            MediaPlayer player = new MediaPlayer(rainSound);
            player.setCycleCount(MediaPlayer.INDEFINITE);
            player.play();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Scene setup
        Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setTitle("Rainy Horror FX");
        stage.setScene(scene);
        stage.show();
    }

    private void resetRaindrop(Line drop) {
        drop.setStartX(rand.nextDouble()*800);
        drop.setEndX(drop.getStartX());
        drop.setStartY(-rand.nextDouble()*600);
        drop.setEndY(drop.getStartY()+10);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
