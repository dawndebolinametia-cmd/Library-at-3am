# Interactive Horror Story Game: The Library at 3 AM

This is a JavaFX application that implements an interactive horror story game set in a mysterious library at 3 AM.

## Features

- **Interactive Story**: Choose-your-own-adventure style narrative with multiple endings
- **Atmospheric Audio**: Background music and sound effects for immersion
- **Visual Elements**: Background images for each scene
- **Typewriter Effect**: Text appears character by character for dramatic effect
- **Multiple Endings**: Good, Bad, and Mysterious endings based on player choices

## Requirements

- Java 11 or higher
- JavaFX SDK (download from https://openjfx.io/)
- MySQL Server running on localhost:3306
- Windows/Linux/Mac OS

## Installation and Setup

1. **Download JavaFX SDK**:
   - Go to https://openjfx.io/
   - Download the JavaFX SDK for your platform
   - Extract it to a folder (e.g., `C:\javafx-sdk-11.0.2`)

2. **Compile the Application**:
   ```
   javac -cp . --module-path <path-to-javafx-lib> --add-modules javafx.controls,javafx.media Main.java
   ```
   Replace `<path-to-javafx-lib>` with the path to your JavaFX SDK lib folder.

3. **Run the Application**:
   ```
   java --module-path <path-to-javafx-lib> --add-modules javafx.controls,javafx.media Main
   ```

## Project Structure

```
LibraryGame3AM/
├── src/
│   ├── Main.java              # Application entry point
│   ├── MainMenu.java          # Main menu screen
│   ├── GameController.java    # Manages game state and navigation
│   ├── StoryNode.java         # Data structure for story nodes
│   ├── StoryData.java         # Contains all story content
│   ├── StoryPanel.java        # Displays story scenes
│   ├── EndingPanel.java       # Displays ending screens
│   └── styles.css             # CSS styling
├── assets/
│   ├── images/                # Background images
│   │   └── placeholder.jpg    # Placeholder image
│   └── audio/                 # Sound files
│       └── placeholder.mp3    # Placeholder audio
└── README.md                  # This file
```

## Assets

The game requires various images and audio files. Place them in the following directories:

### Images (assets/images/)
- main_menu_bg.jpg
- library_main.jpg
- stairs_shadow.jpg
- rare_room.jpg
- desk_terminal.jpg
- catalog_screen.jpg
- smudged_page.jpg
- main_desk_book.jpg
- rain_escape.jpg
- hidden_door.jpg
- good_end.jpg
- bad_end.jpg
- mysterious_end.jpg
- button_default.png
- button_hover.png

### Audio (assets/audio/)
- rain_distant.mp3
- whisper_loop.mp3
- footsteps_soft.mp3
- keyboard_clicks.mp3
- low_drone.mp3
- warm_chime.mp3
- sudden_rain.mp3
- ambience_brew.mp3

If assets are missing, the game will use placeholders and continue running.

## Story Overview

You find yourself in a university library at 3 AM during a rainstorm. Strange occurrences and choices lead to different endings:

- **Good Ending**: Make choices that confront and resolve the mystery
- **Bad Ending**: Attempt to flee or ignore warnings
- **Mysterious Ending**: Ambiguous choices that leave the story open

## Development Notes

- The game uses JavaFX for the GUI
- Audio is handled with MediaPlayer
- Story data is stored in a static map for simplicity
- CSS is used for styling UI elements

## Progress Table for Database Connectivity

| Step | Description | Status |
|------|-------------|--------|
| 1 | Ensure MySQL server is running on localhost:3306 | ✅ Completed (Connection test passed) |
| 2 | Create 'library_game' database if not exists | ⏳ Pending (Auto-created on first run) |
| 3 | Compile DatabaseManager.java with MySQL connector | ✅ Completed |
| 4 | Test database connection using TestConnection.java | ✅ Completed (MySQL connection successful) |
| 5 | Verify table 'progress' is auto-created on first run | ⏳ Pending (Check after game launch) |
| 6 | Test save progress functionality in game | ⏳ Pending (Requires user interaction) |
| 7 | Test load progress functionality in game | ⏳ Pending (Requires user interaction) |
| 8 | Handle connection errors gracefully (e.g., if MySQL not running) | ⏳ Pending (Test edge case) |

**Overall Status:** Basic compilation done. Database setup and testing pending. Game runs with placeholders if DB fails.

## Troubleshooting

- **JavaFX not found**: Ensure the --module-path and --add-modules are correctly set
- **Missing assets**: Place required files in assets/ directories or use placeholders
- **Compilation errors**: Check Java version (11+) and JavaFX SDK version compatibility
- **Database connection failed**: Ensure MySQL is running on localhost:3306 and 'library_game' database exists

## License

This project is for educational purposes. Feel free to modify and distribute.
