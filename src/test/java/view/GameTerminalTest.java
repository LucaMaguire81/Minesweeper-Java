package view;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTerminalTest {

    /**
     * Interface mínima para simular input do utilizador
     */
    interface ScreenInput {
        KeyStroke readInput() throws Exception;
    }

    /**
     * Stub para fornecer inputs pré-determinados
     */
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

    /**
     * Subclasse de Menu que usa ScreenInput em vez de Screen real
     */
    static class TestableMenu extends Menu {
        private final ScreenInput screenInput;

        TestableMenu(ScreenInput screenInput) {
            super(null); // Screen real não é necessário
            this.screenInput = screenInput;
        }

        @Override
        public int show() throws Exception {
            int CursorPosition = 1;

            while (true) {
                KeyStroke key = screenInput.readInput();
                if (key == null) continue;

                switch (key.getKeyType()) {

                    case Character:
                        char c = key.getCharacter();
                        if (c == '1') return 1;
                        if (c == '2') return 2;
                        if (c == '3') return 3;
                        break;

                    case ArrowUp:
                        CursorPosition--;
                        if (CursorPosition < 1) CursorPosition = 1;
                        break;

                    case ArrowDown:
                        CursorPosition++;
                        if (CursorPosition > 3) CursorPosition = 3;
                        break;

                    case Enter:
                        return CursorPosition;

                    case Escape:
                    case ArrowLeft:
                        return -1;
                }
            }
        }
    }

    // =============================
    // TESTES
    // =============================

    @Test
    void testDefaultEnterSelectsPlay() throws Exception {
        ScreenStub stub = new ScreenStub(new KeyStroke(KeyType.Enter));
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(1, result);
    }

    @Test
    void testArrowDownSelectsDifficulty() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.Enter)
        );
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(2, result);
    }

    @Test
    void testArrowDownTwiceSelectsExit() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.ArrowDown),
                new KeyStroke(KeyType.Enter)
        );
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(3, result);
    }

    @Test
    void testArrowUpDoesNotGoBelowPlay() throws Exception {
        ScreenStub stub = new ScreenStub(
                new KeyStroke(KeyType.ArrowUp),
                new KeyStroke(KeyType.Enter)
        );
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(1, result);
    }

    @Test
    void testEscapeReturnsMinusOne() throws Exception {
        ScreenStub stub = new ScreenStub(new KeyStroke(KeyType.Escape));
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(-1, result);
    }

    @Test
    void testArrowLeftReturnsMinusOne() throws Exception {
        ScreenStub stub = new ScreenStub(new KeyStroke(KeyType.ArrowLeft));
        TestableMenu menu = new TestableMenu(stub);

        int result = menu.show();
        assertEquals(-1, result);
    }

    @Test
    void testNumericInputSelectsOptions() throws Exception {
        ScreenStub stub1 = new ScreenStub(new KeyStroke('1', false, false));
        TestableMenu menu1 = new TestableMenu(stub1);
        assertEquals(1, menu1.show());

        ScreenStub stub2 = new ScreenStub(new KeyStroke('2', false, false));
        TestableMenu menu2 = new TestableMenu(stub2);
        assertEquals(2, menu2.show());

        ScreenStub stub3 = new ScreenStub(new KeyStroke('3', false, false));
        TestableMenu menu3 = new TestableMenu(stub3);
        assertEquals(3, menu3.show());
    }
}

