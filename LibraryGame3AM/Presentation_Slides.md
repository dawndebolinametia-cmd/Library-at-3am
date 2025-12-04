# Presentation Slides: Interactive Horror Story Game - The Library at 3 AM

## Slide 1: Title Slide
- **Title:** Interactive Horror Story Game: The Library at 3 AM
- **Presenter:** Debolina Metia
- **Roll No.:** 12345
- **Course:** Computer Science
- **Guide:** Prof. John Doe
- **Semester:** 6th
- **Institution:** XYZ University
- **Submission Date:** October 15, 2023
- **Visual:** Background image of a spooky library at night (use library_main.jpg or similar)

## Slide 2: Agenda
- Introduction & Abstract
- Problem Statement & Objectives
- Technology Stack & Design
- Implementation Steps
- Demo & Results
- Challenges & Limitations
- Conclusion
- Q&A

## Slide 3: Abstract
- **Summary:** This project develops an interactive horror story game set in a mysterious library at 3 AM, using JavaFX for GUI and MySQL for data persistence.
- **Key Features:**
  - Choose-your-own-adventure narrative with multiple endings
  - Atmospheric audio and visual effects
  - Progress saving and name input
  - Typewriter text effects, background music, animations
- **Aim:** Create an engaging horror experience demonstrating JavaFX, database integration, and interactive storytelling.
- **Word Count:** 148
- **Keywords:** Horror Game, JavaFX, MySQL, Interactive Story, Database Persistence
- **Visual:** Screenshots of game scenes (e.g., main menu, story panel, ending)

## Slide 4: Introduction / Background
- Interactive storytelling evolution from books to games
- Horror genres benefit from user choices for tension and replayability
- Project leverages JavaFX for rich GUIs and multimedia, MySQL for progress tracking
- Library at 3 AM setting with atmospheric elements (rain sounds, flickering lights)
- **Visual:** Timeline of interactive media evolution

## Slide 5: Problem Statement
- Traditional static stories lack interactivity
- Many games require complex setups
- Need for a simple, self-contained horror game with progress saving
- No external dependencies beyond basic installations
- **Visual:** Comparison of static vs. interactive stories (icons or diagrams)

## Slide 6: Objectives
- Develop a fully functional interactive horror story game with multiple endings
- Implement progress saving using MySQL database
- Integrate multimedia elements (images, audio) for immersion
- Ensure responsive UI with animations and effects
- Provide user-friendly experience with name input and choice-based navigation
- **Visual:** Bullet points with checkmarks

## Slide 7: Scope & Limitations
- **Scope:**
  - Core game mechanics
  - Story with 20+ nodes
  - Database integration
  - Basic animations
- **Limitations:**
  - No multiplayer
  - Limited to Windows OS
  - Requires MySQL setup
  - Assets must be pre-provided
- **Visual:** Venn diagram or table showing scope vs. limitations

## Slide 8: Use Case Diagram
- **Actors:** Player
- **Use Cases:**
  - Enter Name (Player -> MainMenu)
  - Start Game (Player -> GameController -> StoryPanel)
  - Make Choice (Player -> StoryPanel -> Next Node)
  - Reach Ending (GameController -> EndingPanel)
  - Save/Load Progress (GameController -> DatabaseManager)
- **Visual:** Simple UML use case diagram

## Slide 9: Technology Stack
- **Java 11+:** Programming language
- **JavaFX 17:** GUI framework
- **MySQL 8.0:** Database
- **MySQL Connector/J:** JDBC driver
- **Windows 11:** Operating system
- **Command Prompt:** Compilation/runtime
- **Visual:** Icons for each technology

## Slide 10: System Architecture
- Follows MVC-like pattern:
  - Main (entry point)
  - GameController (logic)
  - StoryPanel/MainMenu/EndingPanel (views)
  - StoryData (model)
  - DatabaseManager (persistence)
- JavaFX handles UI, MediaPlayer for audio, JDBC for DB
- **Diagram:** [Main] -> [GameController] -> [Views] | [DatabaseManager]
- **Visual:** Architecture diagram (boxes and arrows)

## Slide 11: Data Model
- **Table: progress**
  - id INT PRIMARY KEY
  - current_node VARCHAR(255)
  - player_name VARCHAR(255)
- **Inputs:** Player name (text), Choices (button clicks)
- **Outputs:** Story text (typewriter), Images (backgrounds), Audio (playback), Endings (text)
- **Visual:** Database table schema diagram

## Slide 12: Step-by-Step Implementation (Step 1: Setup Environment)
- Download JavaFX SDK and extract
- Install MySQL, create 'library_game' database
- Place assets in assets/ folders
- Compile: javac -cp . --module-path <javafx-lib> --add-modules javafx.controls,javafx.media *.java
- Run: java --module-path <javafx-lib> --add-modules javafx.controls,javafx.media -cp mysql-connector.jar Main
- **Visual:** Screenshot of command prompt compilation

## Slide 13: Step-by-Step Implementation (Step 2: Database Initialization)
- Run TestConnection.java to verify MySQL connection
- DatabaseManager auto-creates 'progress' table on first run
- SQL: CREATE TABLE IF NOT EXISTS progress (id INT PRIMARY KEY, current_node VARCHAR(255), player_name VARCHAR(255))
- **Visual:** MySQL Workbench screenshot showing table creation

## Slide 14: Step-by-Step Implementation (Step 3: Launch Game)
- Execute run command
- Main.java prints README, initializes GameController, sets MainMenu scene
- Player enters name, clicks Start
- **Visual:** Main menu screenshot with name input

## Slide 15: Step-by-Step Implementation (Step 4: Gameplay Navigation)
- GameController loads 'start' node from StoryData map
- StoryPanel displays text with typewriter effect, background image, choice buttons
- Clicking choice calls loadNode(nextId), saves progress: INSERT INTO progress VALUES (1, 'node_id', 'name') ON DUPLICATE UPDATE
- **Visual:** Story panel screenshot with choices

## Slide 16: Step-by-Step Implementation (Step 5: Ending and Restart)
- On ending node (isEnding=true), EndingPanel shows type/text, restart/exit buttons
- Restart resets to MainMenu
- Progress loads on startup: SELECT current_node, player_name FROM progress WHERE id=1
- **Visual:** Ending screen screenshot

## Slide 17: Demo
- **Live Demo:** Run the game (if possible, show on screen)
- Show main menu, enter name, navigate through a few nodes, reach an ending
- Highlight features: typewriter effect, audio, choices, saving
- **Visual:** Screenshots or video clips of gameplay

## Slide 18: Results & Achievements
- Fully functional game with multiple endings
- Successful database integration for progress saving
- Immersive multimedia experience
- Responsive UI with animations
- Educational example of JavaFX and MySQL
- **Visual:** Success metrics (e.g., number of nodes, features implemented)

## Slide 19: Challenges & Solutions
- Handling multimedia assets: Used JavaFX MediaPlayer and ImageView
- Managing game state: Implemented GameController and StoryData map
- Ensuring responsive UI: Utilized JavaFX threading and event handlers
- Database connectivity: Resolved with proper classpath and JDBC setup
- **Visual:** Problem-solution matrix

## Slide 20: Conclusion
- Project successfully demonstrates interactive horror game development
- Achieved all objectives with JavaFX and MySQL
- Provides engaging user experience with horror elements
- Future enhancements: Multiplayer, more platforms, advanced animations
- **Visual:** Summary bullet points with key takeaways

## Slide 21: Q&A
- Open for questions
- **Visual:** Question mark icon or blank slide

## Additional Notes for Presentation
- **Timing:** Aim for 15-20 minutes total (2-3 min per slide)
- **Visuals:** Use high-quality images from assets/ folder, diagrams from draw.io or similar
- **Delivery:** Speak confidently, demonstrate code snippets if needed, engage audience with horror theme
- **Backup:** Have README.md and report ready for reference
