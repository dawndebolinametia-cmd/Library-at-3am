import java.util.List;

public class StoryNode {
    private String id;
    private String text;
    private List<String> imagePaths;
    private boolean isGif;
    private String audioPath;
    private List<Choice> choices;
    private boolean isEnding;
    private String endingType;
    private String endingText;

    public StoryNode(String id, String text, List<String> imagePaths, boolean isGif, String audioPath, List<Choice> choices,
                     boolean isEnding, String endingType, String endingText) {
        this.id = id;
        this.text = text;
        this.imagePaths = imagePaths;
        this.isGif = isGif;
        this.audioPath = audioPath;
        this.choices = choices;
        this.isEnding = isEnding;
        this.endingType = endingType;
        this.endingText = endingText;
    }

    // Backward compatibility constructor for single image
    public StoryNode(String id, String text, String imagePath, String audioPath, List<Choice> choices,
                     boolean isEnding, String endingType, String endingText) {
        this(id, text, List.of(imagePath), false, audioPath, choices, isEnding, endingType, endingText);
    }

    // Getters
    public String getId() { return id; }
    public String getText() { return text; }
    public String getImagePath() { return imagePaths != null && !imagePaths.isEmpty() ? imagePaths.get(0) : null; } // Backward compatibility
    public List<String> getImagePaths() { return imagePaths; }
    public boolean isGif() { return isGif; }
    public String getAudioPath() { return audioPath; }
    public List<Choice> getChoices() { return choices; }
    public boolean isEnding() { return isEnding; }
    public String getEndingType() { return endingType; }
    public String getEndingText() { return endingText; }

    // Inner class for Choice
    public static class Choice {
        private String label;
        private String nextNodeId;

        public Choice(String label, String nextNodeId) {
            this.label = label;
            this.nextNodeId = nextNodeId;
        }

        public String getLabel() { return label; }
        public String getNextNodeId() { return nextNodeId; }
    }
}
