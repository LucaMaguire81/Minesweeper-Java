package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import model.Board;
import model.GameState;
import view.GameView;

public class GameController {

    private final Screen screen;
    private final GameState gameState;
    private int cursorX = 0;
    private int cursorY = 0;
    private final GameView gameView;

    // Production constructor
    public GameController(Screen screen, int numMines) {
        this.screen = screen;
        Board board = new Board();
        this.gameState = new GameState(board, numMines);
        this.gameView = new GameView(screen);
    }

    // Test constructor - ADD THIS
    public GameController(Screen screen, GameState gameState, GameView gameView) {
        this.screen = screen;
        this.gameState = gameState;
        this.gameView = gameView;
    }

    public void start() throws Exception {
        screen.setCursorPosition(null);

        while (!gameState.isGameOver() && !gameState.isGameWin()) {

            gameView.draw(gameState.getBoard(), cursorX, cursorY, gameState.getFlagsLeft(), gameState.getTotalMines());
            KeyStroke key = screen.readInput();
            if (key == null) continue;

            switch (key.getKeyType()) {
                case ArrowUp ->
                        cursorY = Math.max(cursorY - 1, 0);
                case ArrowDown ->
                        cursorY = Math.min(cursorY + 1, 9);
                case ArrowLeft ->
                        cursorX = Math.max(cursorX - 1, 0);
                case ArrowRight ->
                        cursorX = Math.min(cursorX + 1, 9);

                case Character -> {
                    char c = key.getCharacter();
                    if (c == 'd') {
                        gameState.dig(cursorX, cursorY);
                    } else if (c == 'f') {
                        gameState.toggleFlag(cursorX, cursorY);
                    }
                }

                default -> {
                    // ignore other keys
                }
            }
        }

        // Final screen
        gameView.draw(gameState.getBoard(), cursorX, cursorY, gameState.getFlagsLeft(), gameState.getTotalMines());
        gameView.drawEnd(gameState.isGameWin());

        screen.readInput();   // wait for any key
        screen.stopScreen();  // stop exactly once
    }
}
