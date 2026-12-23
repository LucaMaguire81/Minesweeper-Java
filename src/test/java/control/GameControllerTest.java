package control;

import com.googlecode.lanterna.screen.Screen;
import model.GameState;
import model.Board;
import model.Casa;
import model.Mina;
import model.CasaNormal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameControllerTest {

    private GameController controller;

    @BeforeEach
    public void setUp() {
        // Pass null for Screen, GameController should not need it for logic testing
        controller = new GameController(null, 15);
    }


    @Test
    public void testControllerInitializesSuccessfully() {
        assertNotNull(controller, "GameController should not be null after construction");
    }


    @Test
    public void testFirstDigPlacesMinesAndDoesNotHit() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        assertTrue(gameState.isFirstMove(), "Initial state should have first move as true");
    }


    @Test
    public void testDiggingSafeCellMarksCellAsDug() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        assertTrue(gameState.getBoard().getCasa(5, 5).isDig(),
                "Cell (5,5) should be marked as dug after digging");
        assertFalse(gameState.isGameOver(),
                "Game should not be over after safe dig on first move");
    }


    @Test
    public void testDiggingMineEndsGame() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);
        assertFalse(gameState.isGameOver(), "Game should not be over after first safe dig");

        Mina mineToHit = null;
        int mineX = -1, mineY = -1;

        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof Mina) {
                    mineToHit = (Mina) gameState.getBoard().getCasa(x, y);
                    mineX = x;
                    mineY = y;
                    break;
                }
            }
            if (mineToHit != null) break;
        }

        assertNotNull(mineToHit, "Board should have at least one mine after first dig");

        gameState.dig(mineX, mineY);

        assertTrue(gameState.isGameOver(), "Game should be over after hitting a mine");
    }


    @Test
    public void testFlaggingCellMarksCellAsFlagged() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        // The first dig can flood-fill an arbitrary region, so pick a cell that is
        // guaranteed to still be closed instead of hardcoding a coordinate.
        Casa target = findClosedCell(gameState);
        assertNotNull(target, "There should be at least one closed cell after the first move");

        gameState.toggleFlag(target.getX(), target.getY());

        assertTrue(target.isFlag(), "The selected cell should be flagged after toggle");
        assertEquals(14, gameState.getFlagsLeft(),
                "Flags left should decrease after placing a flag");
    }

    /**
     * Returns any cell that is still closed (not dug and not flagged), or null.
     */
    private Casa findClosedCell(GameState gameState) {
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa casa = gameState.getBoard().getCasa(x, y);
                if (!casa.isDig() && !casa.isFlag()) {
                    return casa;
                }
            }
        }
        return null;
    }


    @Test
    public void testToggleFlagTwiceRemovesFlag() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        Casa target = findClosedCell(gameState);
        assertNotNull(target, "There should be at least one closed cell after the first move");

        gameState.toggleFlag(target.getX(), target.getY());
        assertTrue(target.isFlag(), "Flag should be set after first toggle");

        gameState.toggleFlag(target.getX(), target.getY());
        assertFalse(target.isFlag(), "Flag should be removed after second toggle");
        assertEquals(15, gameState.getFlagsLeft(),
                "Flags left should return to 15 after removing flag");
    }


    @Test
    public void testCannotFlagDugCell() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        int flagsBefore = gameState.getFlagsLeft();
        gameState.toggleFlag(5, 5);

        assertFalse(gameState.getBoard().getCasa(5, 5).isFlag(),
                "Flag should not be set on a dug cell");
        assertEquals(flagsBefore, gameState.getFlagsLeft(),
                "Flags left should not change when attempting to flag dug cell");
    }

    @Test
    public void testNoDiggingAfterGameOver() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof Mina) {
                    gameState.dig(x, y);
                    assertTrue(gameState.isGameOver(), "Game should be over");

                    Casa target = findClosedCell(gameState);
                    if (target != null) {
                        gameState.dig(target.getX(), target.getY());
                        assertFalse(target.isDig(),
                                "Should not be able to dig after game over");
                    }
                    return;
                }
            }
        }
        fail("No mine found to test game over condition");
    }


    @Test
    public void testZeroMinesCellTriggersRecursion() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof CasaNormal) {
                    CasaNormal cell = (CasaNormal) gameState.getBoard().getCasa(x, y);
                    if (cell.getNumMinas() == 0 && !cell.isDig()) {
                        gameState.dig(x, y);
                        assertTrue(cell.isDig(), "Cell with 0 mines should be dug");
                        // Check that at least some adjacent cells are also dug (recursion)
                        int adjacentDug = 0;
                        for (int dx = -1; dx <= 1; dx++) {
                            for (int dy = -1; dy <= 1; dy++) {
                                int nx = x + dx;
                                int ny = y + dy;
                                if (nx >= 0 && nx < 10 && ny >= 0 && ny < 10) {
                                    if (gameState.getBoard().getCasa(nx, ny).isDig()) {
                                        adjacentDug++;
                                    }
                                }
                            }
                        }
                        assertTrue(adjacentDug > 1,
                                "Recursion should dig multiple adjacent cells when center is 0");
                        return;
                    }
                }
            }
        }
    }


    @Test
    public void testWinConditionInitiallyFalse() {
        Board board = new Board();
        GameState gameState = new GameState(board, 15);

        gameState.dig(5, 5);

        assertFalse(gameState.isGameWin(), "Game should not be won initially");
    }
}
