import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoryData {
    private static Map<String, StoryNode> storyNodes = new HashMap<>();

    static {
        // Initialize all story nodes exactly as provided
        storyNodes.put("start", new StoryNode(
            "start",
            "The clock in the courtyard bleeds three thin chimes into the night. The campus is a hush of drainage and distant lights. You duck into the library because the rain is sudden and sharp, and because the library always feels like a place that remembers you. The main hall smells of dust and old ink. The digital clock above the reference desk reads 03:00. A single bulb spills a tired circle of light over the circulation desk. There is a soft scrape from the second floor stacks.",
            "assets/images/library_main.jpg",
            "assets/audio/rain_distant.mp3",
            Arrays.asList(
                new StoryNode.Choice("Investigate the scrape on the second floor", "stair_choice"),
                new StoryNode.Choice("Approach the desk and check the computers", "desk_choice")
            ),
            false, null, null
        ));

        storyNodes.put("stair_choice", new StoryNode(
            "stair_choice",
            "The staircase yawns into shadow. Every step is a small confession. You climb quietly; the rail is cold. The scrape repeats above you — a slow, measured dragging, like something rearranging itself.",
            "assets/images/stairs_shadow.jpg",
            "assets/audio/footsteps_soft.mp3",
            Arrays.asList(
                new StoryNode.Choice("Follow the sound toward the Rare Books room", "rare_room"),
                new StoryNode.Choice("Call out, ask if anyone is there", "call_out")
            ),
            false, null, null
        ));

        storyNodes.put("desk_choice", new StoryNode(
            "desk_choice",
            "The terminal is awake with an old login screen. On the sticky note beneath the monitor, a single typed line: 'Don’t trust the catalog after midnight.' The lights flicker as the thought strikes — who left a warning taped to a library PC?",
            "assets/images/desk_terminal.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Open the catalog and search recent checkouts", "catalog"),
                new StoryNode.Choice("Tear the note off and pocket it", "pocket_note")
            ),
            false, null, null
        ));

        storyNodes.put("rare_room", new StoryNode(
            "rare_room",
            "The Rare Books room smells like lacquer and secrets. Glass cabinets hide leather-bound spines that look like they could contain planets. The dragging stops. A single chair faces an empty lectern. The lectern has a book open, but the text is smudged as if somebody read it with wet hands.",
            "assets/images/rare_room.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Read the smudged page", "read_smudge"),
                new StoryNode.Choice("Leave the room quietly", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("call_out", new StoryNode(
            "call_out",
            "Your voice cracks in the stairwell. For a moment nothing answers but the building’s old pipes. Then, faint and echoing, a voice answers with " + GameData.playerName + " — spoken exactly as " + GameData.playerName + "'s mother used to call " + GameData.playerName + " when " + GameData.playerName + " was five. It comes from the Rare Books room.",
            "assets/images/stairs_shadow.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Rush toward the voice", "rare_room"),
                new StoryNode.Choice("Refuse, go back to the main hall", "main_hall_return")
            ),
            false, null, null
        ));

        storyNodes.put("catalog", new StoryNode(
            "catalog",
            "The catalog is a thin web of late-night checkouts. One name repeats in the logs for months — a student who vanished a year ago. Their checkout times end exactly at 03:00. Under the username, someone has added a comment: 'Do not open the last entry'.",
            "assets/images/catalog_screen.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Open the last entry anyway", "open_entry"),
                new StoryNode.Choice("Close the catalog and leave", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("pocket_note", new StoryNode(
            "pocket_note",
            "You slip the note into your pocket. The paper is warm, as if someone had just held it. A faint dampness stains the corner. A whisper brushes past your ear: 'You should not have taken that.'",
            "assets/images/pocket_note.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Check your phone for clues", "phone_clue"),
                new StoryNode.Choice("Drop the note back where it was", "drop_note_back")
            ),
            false, null, null
        ));

        storyNodes.put("read_smudge", new StoryNode(
            "read_smudge",
            "The words dissolve into a pattern that looks almost like a face when you squint. You feel a pressure behind your eyes and realize the page is cold to the touch. When you look up, the lectern is empty, and a print of a palm is left on the wood.",
            "assets/images/smudged_page.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Press your palm to the lectern where the print is", "press_palm"),
                new StoryNode.Choice("Step away — this is wrong", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("leave_quiet", new StoryNode(
            "leave_quiet",
            "You move like a slow tide back toward the main hall. The lights seem to pull away from you. When you reach the main hall, you find a single book left on the circulation desk: its cover is embossed with your initials.",
            "assets/images/main_desk_book.jpg",
            "assets/audio/low_drone.mp3",
            Arrays.asList(
                new StoryNode.Choice("Open the book with your initials", "open_personal_book"),
                new StoryNode.Choice("Run out into the rain", "run_rain")
            ),
            false, null, null
        ));

        storyNodes.put("open_entry", new StoryNode(
            "open_entry",
            "The last entry is not a book record. It is a short log written by the missing student. The last line reads: 'I heard the stacks breathe. I answered. It asked for a name.' As your eyes finish that sentence, the screen glitches and shows your own name for a single frame.",
            "assets/images/catalog_screen.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Shut everything down and leave", "run_rain"),
                new StoryNode.Choice("Search CCTV feeds in the staff room", "cctv_search")
            ),
            false, null, null
        ));

        storyNodes.put("phone_clue", new StoryNode(
            "phone_clue",
            "Your phone shows a photo you don't remember taking — a dark aisle between stacks. Tucked in the corner of the photo is a reflection that looks like someone standing behind you.",
            "assets/images/phone_clue.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Turn around slowly", "turn_around"),
                new StoryNode.Choice("Run to the exit", "run_rain")
            ),
            false, null, null
        ));

        storyNodes.put("press_palm", new StoryNode(
            "press_palm",
            "Cold spreads through your bones and an image flashes behind your eyes: rows of faces pressed into shelves, mouths open as if trying to speak. A small key falls from inside the lectern and clinks at your feet.",
            "assets/images/press_palm.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Pick up the key", "pick_key"),
                new StoryNode.Choice("Leave the key and back away", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("open_personal_book", new StoryNode(
            "open_personal_book",
            "Your name is written on the first page, followed by the line: 'Tonight, she will choose a voice to borrow.' The book flips its own page and the handwriting continues, as if someone else is adding lines now.",
            "assets/images/main_desk_book.jpg",
            "assets/audio/low_drone.mp3",
            Arrays.asList(
                new StoryNode.Choice("Read aloud the next line", "read_aloud"),
                new StoryNode.Choice("Smash the book shut", "smash_book")
            ),
            false, null, null
        ));

        storyNodes.put("run_rain", new StoryNode(
            "run_rain",
            "You run into the rain without looking back. The lights of the campus blur. For a moment you feel the world steady — then the sound of pages flapping like wings, and the rain is writing names on your skin.",
            Arrays.asList("assets/images/rain_escape.jpg", "assets/images/rain_escape1.jpg"),
            false,
            "assets/audio/sudden_rain.mp3",
            null,
            true, "BAD", "You ran, but the library keeps what it is owed. In the morning, your belongings are found at the threshold and no one remembers you staying. The notes on the desk say only: 'Took what was overdue.'"
        ));

        storyNodes.put("pick_key", new StoryNode(
            "pick_key",
            "The key warms to your touch. It has a single tooth shaped oddly, like the silhouette of a closed book. A whisper says: 'Under the stacks.'",
            "assets/images/pick_key.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Find the hidden door under the stacks", "hidden_door"),
                new StoryNode.Choice("Pocket the key and leave", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("cctv_search", new StoryNode(
            "cctv_search",
            "The staff room monitors show a loop of empty aisles. One feed glitches and reveals a pale face pressed against the glass on the third floor. When you switch feeds, the face is gone, but the timestamp shows '03:00' and beneath it, a filename: '" + GameData.playerName + "_last.jpg'",
            "assets/images/cctv_search.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Trace who uploaded the file", "trace_upload"),
                new StoryNode.Choice("Leave the room — you've seen enough", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("turn_around", new StoryNode(
            "turn_around",
            "There is no one there. But the shelf edge is damp, and on it a single book is open to a photo of you walking into the library. The photo is timestamped five seconds from now.",
            "assets/images/turn_around.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Smash the book and run", "smash_book"),
                new StoryNode.Choice("Stand still and watch the timestamp", "watch_timestamp")
            ),
            false, null, null
        ));

        storyNodes.put("read_aloud", new StoryNode(
            "read_aloud",
            "Your voice takes on a weight not entirely yours. The next line of the book writes itself as you speak and a doorway slits open in the floorboards near the lectern. From it rises a sound like a thousand bookmarks opening at once.",
            "assets/images/read_aloud.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Climb down the doorway", "descend"),
                new StoryNode.Choice("Stop, this is too far", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("smash_book", new StoryNode(
            "smash_book",
            "You slam the book shut. The whole library shudders, then settles. When you open it again moments later, the pages are blank — except for one line at the very end: 'You thought you could stop it.'",
            "assets/images/smash_book.jpg",
            "assets/audio/low_drone.mp3",
            Arrays.asList(
                new StoryNode.Choice("Search for the book's owner", "trace_upload"),
                new StoryNode.Choice("Leave and never return", "run_rain")
            ),
            false, null, null
        ));

        storyNodes.put("hidden_door", new StoryNode(
            "hidden_door",
            "The key turns in a rusted lock and a narrow staircase descends into a space beneath the stacks. Down there, shelves curve like ribs and in the circle of a broken lamp, dozens of names are carved into the wood. One of them is your own.",
            "assets/images/hidden_door.jpg",
            "assets/audio/ambience_brew.mp3",
            Arrays.asList(
                new StoryNode.Choice("Carve your name into the wood and stay", "good_ending"),
                new StoryNode.Choice("Flee up the stairs", "run_rain")
            ),
            false, null, null
        ));

        storyNodes.put("trace_upload", new StoryNode(
            "trace_upload",
            "Tracing the upload reveals a staff account that hasn't logged in since the student vanished. The account's home directory contains a single audio file labeled 'closing.mp3'. When you play it, you hear your own voice whisper: 'Close the book. Tell them your name.'",
            "assets/images/trace_upload.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Follow the instruction — say your name", "say_name"),
                new StoryNode.Choice("Delete the file and leave", "run_rain")
            ),
            false, null, null
        ));

        storyNodes.put("say_name", new StoryNode(
            "say_name",
            "When you say your name, the sound doesn't echo; it folds, and the library answers like someone repeating the last thing you said. A small panel in the floor slides open and inside is a card that reads: 'You chose to be remembered.'",
            "assets/images/say_name.jpg",
            "assets/audio/warm_chime.mp3",
            Arrays.asList(
                new StoryNode.Choice("Take the card and keep it", "good_ending"),
                new StoryNode.Choice("Leave the card and step away", "mysterious_path")
            ),
            false, null, null
        ));

        storyNodes.put("watch_timestamp", new StoryNode(
            "watch_timestamp",
            "The timestamp ticks forward. At the exact second, the photo shows a figure standing behind you. You spin, but the figure steps forward from the photo itself — a shadow crossing into the room.",
            "assets/images/watch_timestamp.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Grab the figure's arm", "grab_arm"),
                new StoryNode.Choice("Let it come closer", "mysterious_path")
            ),
            false, null, null
        ));

        storyNodes.put("grab_arm", new StoryNode(
            "grab_arm",
            "You catch cloth that is not cloth but the suggestion of cloth. The figure dissolves in your grip into a pile of loose paper. In the pile is a small key and an index card with a single phrase: 'Keep the light.'",
            "assets/images/grab_arm.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Use the key on the lectern", "pick_key"),
                new StoryNode.Choice("Pocket the card and leave", "mysterious_path")
            ),
            false, null, null
        ));

        storyNodes.put("mysterious_path", new StoryNode(
            "mysterious_path",
            "You step back and let the world fold around the moment. The library doesn't take you. It keeps you in a way that is quieter and more clever: you forget certain mornings, your reflection blurs, and sometimes you find books on your shelf you don't remember borrowing. It is neither punishment nor reward. It is patience.",
            "assets/images/mysterious_end.jpg",
            "assets/audio/ambience_brew.mp3",
            null,
            true, "MYSTERIOUS", "You are remembered differently now. Not lost entirely, not free — arranged. The library keeps one eye open for you."
        ));

        storyNodes.put("good_ending", new StoryNode(
            "good_ending",
            "You choose to bind the story into the shelves purposefully — to return what was taken. The pressing hush in the room lightens. A warm, faint light gathers at the spine of each book, and you feel a hand briefly, like a friend squeezing your shoulder in thanks. The name carved into the wood glows once and then dims.",
            "assets/images/good_end.jpg",
            "assets/audio/warm_chime.mp3",
            null,
            true, "GOOD", "You leave with a sense that debts were settled. You are tired and whole. The rain has stopped."
        ));

        // Add missing nodes
        storyNodes.put("main_hall_return", new StoryNode(
            "main_hall_return",
            "You decide not to follow the voice. Instead, you turn back toward the main hall, your heart pounding. The library seems to sigh as you retreat, the shadows lengthening behind you. You reach the main hall safely, but the air feels heavier, as if the building is watching you leave.",
            "assets/images/library_main.jpg",
            "assets/audio/footsteps_soft.mp3",
            Arrays.asList(
                new StoryNode.Choice("Go back to the start", "start"),
                new StoryNode.Choice("Leave quietly", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("drop_note_back", new StoryNode(
            "drop_note_back",
            "You decide to drop the note back where you found it. As you place it on the desk, the paper feels colder, and a faint whisper echoes in your mind: 'You could have kept it.' The terminal hums softly, as if alive.",
            "assets/images/desk_terminal.jpg",
            "assets/audio/keyboard_clicks.mp3",
            Arrays.asList(
                new StoryNode.Choice("Go back to the desk choice", "desk_choice"),
                new StoryNode.Choice("Leave quietly", "leave_quiet")
            ),
            false, null, null
        ));

        storyNodes.put("descend", new StoryNode(
            "descend",
            "You climb down the doorway into the floorboards. The space below is a labyrinth of forgotten shelves, filled with books that whisper secrets. At the center, a pedestal holds a single, glowing tome. As you approach, the whispers coalesce into a single voice: 'Choose your ending.'",
            "assets/images/descend.jpg",
            "assets/audio/whisper_loop.mp3",
            Arrays.asList(
                new StoryNode.Choice("Embrace the light", "good_ending"),
                new StoryNode.Choice("Let the shadows take you", "mysterious_path")
            ),
            false, null, null
        ));

    }

    public static StoryNode getNode(String id) {
        return storyNodes.get(id);
    }

    public static Map<String, StoryNode> getAllNodes() {
        return storyNodes;
    }
}
