package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import model.DifficultyModel;
import view.DifficultyView;

/**
 * Controller class for Difficulty menu
 * Handles user input and coordinates between Model and View
 */
public class DifficultyController {

    private final Screen screen;
    private final DifficultyModel model;
    private final DifficultyView view;
    private int cursorPosition;

    public DifficultyController(Screen screen) {
        this.screen = screen;
        this.model = new DifficultyModel();
        this.view = new DifficultyView(screen, model);
        this.cursorPosition = 1; // Start at Easy difficulty
    }

    /**
     * Shows the difficulty menu and returns the user's selection
     *
     * @return Selected difficulty (1=Easy, 2=Medium, 3=Hard) or -1 if cancelled
     * @throws Exception If screen operations fail
     */
    public int show() throws Exception {
        while (true) {
            // Update view with current cursor position
            view.render(cursorPosition);

            // Handle user input
            KeyStroke key = screen.readInput();
            int result = handleInput(key);

            // If user made a selection or cancelled, return
            if (result != 0) {
                return result;
            }
        }
    }

    /**
     * Handles keyboard input and updates cursor position
     *
     * @param key The key pressed by the user
     * @return 0 if still selecting, otherwise the selected difficulty or -1 if cancelled
     */
    private int handleInput(KeyStroke key) {
        if (key == null) {
            return 0;
        }

        switch (key.getKeyType()) {
            case Character:
                return handleCharacterInput(key.getCharacter());

            case ArrowUp:
                moveCursorUp();
                return 0;

            case ArrowDown:
                moveCursorDown();
                return 0;

            case ArrowLeft:
            case Escape:
                return DifficultyModel.CANCELLED;

            case Enter:
            case ArrowRight:
                return cursorPosition;

            default:
                return 0;
        }
    }

    /**
     * Handles numeric character input (1, 2, 3)
     *
     * @param character The character entered
     * @return Selected difficulty or 0 if invalid input
     */
    private int handleCharacterInput(char character) {
        switch (character) {
            case '1':
                return DifficultyModel.EASY;
            case '2':
                return DifficultyModel.MEDIUM;
            case '3':
                return DifficultyModel.HARD;
            default:
                return 0;
        }
    }

    /**
     * Moves cursor up (cycles to Hard if at Easy)
     */
    private void moveCursorUp() {
        cursorPosition--;
        if (cursorPosition < 1) {
            cursorPosition = 1;
        }
    }

    /**
     * Moves cursor down (cycles to Easy if at Hard)
     */
    private void moveCursorDown() {
        cursorPosition++;
        if (cursorPosition > model.getTotalDifficulties()) {
            cursorPosition = model.getTotalDifficulties();
        }
    }

    /**
     * Gets the currently selected difficulty
     *
     * @return DifficultyLevel object with all difficulty parameters
     */
    public DifficultyModel.DifficultyLevel getSelectedDifficulty() {
        return model.getDifficulty(cursorPosition);
    }

    /**
     * Gets the model
     *
     * @return The DifficultyModel
     */
    public DifficultyModel getModel() {
        return model;
    }
}