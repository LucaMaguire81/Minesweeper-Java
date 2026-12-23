package model;


public class DifficultyModel {

    // Difficulty level constants
    public static final int EASY = 1;
    public static final int MEDIUM = 2;
    public static final int HARD = 3;
    public static final int CANCELLED = -1;

    // Difficulty configurations
    private final DifficultyLevel[] difficulties;
    private int selectedDifficulty;

    public DifficultyModel() {
        this.difficulties = new DifficultyLevel[]{
                new DifficultyLevel("Easy", "", 5, 8, 10, 12),
                new DifficultyLevel("Medium", "", 10, 10, 15, 18),
                new DifficultyLevel("Hard", "", 15, 15, 20, 20)
        };
        this.selectedDifficulty = EASY;
    }

    public DifficultyLevel[] getDifficulties() {
        return difficulties;
    }

    public DifficultyLevel getDifficulty(int index) {
        if (index >= 1 && index <= difficulties.length) {
            return difficulties[index - 1];
        }
        return null;
    }

    public void setSelectedDifficulty(int difficulty) {
        this.selectedDifficulty = difficulty;
    }

    public int getSelectedDifficulty() {
        return selectedDifficulty;
    }

    public int getTotalDifficulties() {
        return difficulties.length;
    }

    /**
     * Inner class representing a single difficulty level
     */
    public static class DifficultyLevel {
        private final String name;
        private final String description;
        private final int width;
        private final int height;
        private final int mines;
        private final int flags;

        public DifficultyLevel(String name, String description, int width, int height, int mines, int flags) {
            this.name = name;
            this.description = description;
            this.width = width;
            this.height = height;
            this.mines = mines;
            this.flags = flags;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public int getMines() {
            return mines;
        }

        public int getFlags() {
            return flags;
        }

        @Override
        public String toString() {
            return name ;
        }
    }
}