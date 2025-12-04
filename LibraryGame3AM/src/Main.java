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
