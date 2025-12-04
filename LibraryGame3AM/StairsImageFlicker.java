import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.Random;

public class StairsImageFlicker extends Application {

    private ImageView stairView;
    private Random random = new Random();

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();

        // Load stairs image
        Image stairImage = new Image("file:assets/images/stairs_shadow.jpg"); // make sure filename matches
        stairView = new ImageView(stairImage);
        stairView.setFitWidth(600); // adjust as needed
        stairView.setPreserveRatio(true);
        stairView.setX(0);
        stairView.setY(0);
        root.getChildren().add(stairView);

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Flickering Stairs Image");
        primaryStage.setScene(scene);
        primaryStage.show();

    // AnimationTimer for flickering effect
    AnimationTimer timer = new AnimationTimer() {
        private int frameCount = 0;

        @Override
        public void handle(long now) {
            frameCount++;
            if (frameCount % 30 == 0) { // update every 30 frames for slower flicker
                double opacity = 0.7 + random.nextDouble() * 0.3; // flicker between 0.7 and 1.0
                stairView.setOpacity(opacity);
            }
        }
    };
        timer.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


