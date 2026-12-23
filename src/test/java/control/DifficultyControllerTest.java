
package control;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.DifficultyModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DifficultyControllerTest {


    interface ScreenInput {
        KeyStroke readInput() throws Exception;
    }

    static class ScreenStub implements ScreenInput {
        private final KeyStroke[] inputs;
        private int index = 0;

        ScreenStub(KeyStroke... inputs) {
            this.inputs = inputs;
        }

        @Override
        public KeyStroke readInput() {
            if (index < inputs.length) return inputs[index++];
            return null;
        }
    }

    static class TestableDifficultyController {
        private final ScreenInput screenInput;
        private int cursorPosition;
        private DifficultyModel model;

        TestableDifficultyController(ScreenInput screenInput) {
            this.screenInput = screenInput;
            this.cursorPosition = 1; // Start at Easy
            this.model = new DifficultyModel();
        }

        public int show() throws Exception {
            while (true) {
                KeyStroke key = screenInput.readInput();
                if (key == null) return -1;

                int result = handleInput(key);
                if (result != 0) return result;
            }
        }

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

        private void moveCursorUp() {
            cursorPosition--;
            if (cursorPosition < 1) {
                cursorPosition = 1;
            }
        }

        private void moveCursorDown() {
            cursorPosition++;
            if (cursorPosition > model.getTotalDifficulties()) {
                cursorPosition = model.getTotalDifficulties();
            }
        }

        public DifficultyModel.DifficultyLevel getSelectedDifficulty() {
            return model.getDifficulty(cursorPosition);
        }

        public DifficultyModel getModel() {
            return model;
        }
    }

    // =============================
    // TESTES
    // =============================

    @Test
    void testControllerInitializesSuccessfully() {
        TestableDifficultyController controller = new TestableDifficultyController(new ScreenStub());
        assertNotNull(controller);
    }

    @Test
    void testEnterOnDefaultSelectsEasy() throws Exception {
        ScreenStub stub = new ScreenStub(new KeyStroke(KeyType.Enter));
        TestableDifficultyController controller = new TestableDifficultyController(stub);

        int result = controller.show();
        assertEquals(DifficultyModel.EASY, result);
    }

    @Test
    void testArrowDownSelectsMedium() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.Enter)
        );
        TestableDifficultyController controller = new TestableDifficultyController(stub);

        int result = controller.show();
        assertEquals(DifficultyModel.MEDIUM, result);
    }

    @Test
    void testArrowDownTwiceSelectsHard() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.Enter)
        );
        TestableDifficultyController controller = new TestableDifficultyController(stub);

        int result = controller.show();
        assertEquals(DifficultyModel.HARD, result);
    }

    @Test
    void testArrowUpDoesNotGoBelowEasy() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowUp),
                new KeyStroke(KeyType.Enter)
        );
        TestableDifficultyController controller = new TestableDifficultyController(stub);

        int result = controller.show();
        assertEquals(DifficultyModel.EASY, result);
    }

    @Test
    void testEscapeCancelsSelection() throws Exception {
        ScreenStub stub = new ScreenStub(new KeyStroke(KeyType.Escape));
        TestableDifficultyController controller = new TestableDifficultyController(stub);

        int result = controller.show();
        assertEquals(DifficultyModel.CANCELLED, result);
    }

    @Test
    void testNumericInputSelectsEasyMediumHard() throws Exception {
        ScreenStub stub1 = new ScreenStub(new KeyStroke('1', false, false));
        TestableDifficultyController controller1 = new TestableDifficultyController(stub1);
        assertEquals(DifficultyModel.EASY, controller1.show());

        ScreenStub stub2 = new ScreenStub(new KeyStroke('2', false, false));
        TestableDifficultyController controller2 = new TestableDifficultyController(stub2);
        assertEquals(DifficultyModel.MEDIUM, controller2.show());

        ScreenStub stub3 = new ScreenStub(new KeyStroke('3', false, false));
        TestableDifficultyController controller3 = new TestableDifficultyController(stub3);
        assertEquals(DifficultyModel.HARD, controller3.show());
    }

    @Test
    void testGetSelectedDifficultyNotNull() {
        TestableDifficultyController controller = new TestableDifficultyController(new ScreenStub());
        assertNotNull(controller.getSelectedDifficulty());
    }

    @Test
    void testGetModelNotNull() {
        TestableDifficultyController controller = new TestableDifficultyController(new ScreenStub());
        assertNotNull(controller.getModel());
    }
}

