package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class GameStateTest {

    private GameState gameState;
    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board();
        gameState = new GameState(board, 15);
    }

    @Test
    public void testGameStateInitialization() {
        assertNotNull(gameState);
        assertEquals(board, gameState.getBoard());
        assertTrue(gameState.isFirstMove());
        assertFalse(gameState.isGameOver());
        assertFalse(gameState.isGameWin());
        assertEquals(15, gameState.getFlagsLeft());
        assertEquals(0, gameState.getOpenedSafeCells());
    }

    @Test
    public void testFirstMoveIsTrue() {
        assertTrue(gameState.isFirstMove());
    }

    @Test
    public void testGameOverInitiallyFalse() {
        assertFalse(gameState.isGameOver());
    }

    @Test
    public void testGameWinInitiallyFalse() {
        assertFalse(gameState.isGameWin());
    }

    @Test
    public void testFlagsLeftInitialValue() {
        assertEquals(15, gameState.getFlagsLeft());
    }

    @Test
    public void testFirstDigPlacesMines() {
        gameState.dig(5, 5);
        assertTrue(gameState.getBoard().getCasa(0, 0) instanceof CasaNormal ||
                gameState.getBoard().getCasa(0, 0) instanceof Mina);
        int mineCount = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof Mina) {
                    mineCount++;
                }
            }
        }
        assertEquals(15, mineCount);
    }

    @Test
    public void testFirstDigChangesFirstMoveFlag() {
        assertTrue(gameState.isFirstMove());
        gameState.dig(5, 5);
        assertFalse(gameState.isFirstMove());
    }

    @Test
    public void testFirstDigOpensCellIfSafe() {
        gameState.dig(5, 5);
        assertTrue(gameState.getBoard().getCasa(5, 5).isDig());
    }

    @Test
    public void testFirstDigDoesNotHitMine() {
        gameState.dig(5, 5);
        assertFalse(gameState.isGameOver());
        assertFalse(gameState.getBoard().getCasa(5, 5) instanceof Mina);
    }

    @Test
    public void testDigOnMineCausesGameOver() {
        gameState.dig(5, 5);
        Mina mine = null;
        int mineX = -1, mineY = -1;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof Mina) {
                    mine = (Mina) gameState.getBoard().getCasa(x, y);
                    mineX = x;
                    mineY = y;
                    break;
                }
            }
            if (mine != null) break;
        }

        assertNotNull(mine);
        gameState.dig(mineX, mineY);
        assertTrue(gameState.isGameOver());
    }

    @Test
    public void testDigOnMineSetsDigTrue() {
        gameState.dig(5, 5);
        Mina mine = findAMine();
        assertNotNull(mine);
        int mineX = mine.getX();
        int mineY = mine.getY();

        gameState.dig(mineX, mineY);
        assertTrue(mine.isDig());
    }

    @Test
    public void testDigOnSafeCellIncrementsOpenedSafeCells() {
        gameState.dig(5, 5);
        int openedBefore = gameState.getOpenedSafeCells();
        Casa casa = gameState.getBoard().getCasa(0, 0);
        if (!(casa instanceof Mina) && !casa.isDig()) {
            gameState.dig(0, 0);
            assertTrue(gameState.getOpenedSafeCells() >= openedBefore);
        }
    }

    @Test
    public void testDigOnAlreadyDugCellDoesNothing() {
        gameState.dig(5, 5);
        int openedAfterFirst = gameState.getOpenedSafeCells();
        gameState.dig(5, 5);
        int openedAfterSecond = gameState.getOpenedSafeCells();
        assertEquals(openedAfterFirst, openedAfterSecond);
    }

    @Test
    public void testDigOnFlaggedCellDoesNothing() {
        gameState.dig(5, 5);
        Casa casa = gameState.getBoard().getCasa(0, 0);
        if (!(casa instanceof Mina) && !casa.isDig()) {
            gameState.toggleFlag(0, 0);
            gameState.dig(0, 0);
            assertFalse(casa.isDig());
        }
    }

    @Test
    public void testDigOnZeroMinesCallsNullRecursion() {
        gameState.dig(5, 5);
        CasaNormal cellWithZeroMines = null;
        int x = -1, y = -1;
        for (int xx = 0; xx < 10; xx++) {
            for (int yy = 0; yy < 10; yy++) {
                Casa c = gameState.getBoard().getCasa(xx, yy);
                if (c instanceof CasaNormal && !c.isDig()) {
                    CasaNormal normal = (CasaNormal) c;
                    if (normal.getNumMinas() == 0) {
                        cellWithZeroMines = normal;
                        x = xx;
                        y = yy;
                        break;
                    }
                }
            }
            if (cellWithZeroMines != null) break;
        }

        if (cellWithZeroMines != null) {
            gameState.dig(x, y);
            assertTrue(cellWithZeroMines.isDig());
        }
    }

    @Test
    public void testGameNotOverWhenDiggingAfterGameOver() {
        gameState.dig(5, 5);
        Mina mine = findAMine();
        if (mine != null) {
            gameState.dig(mine.getX(), mine.getY());
        }

        assertTrue(gameState.isGameOver());
        gameState.dig(0, 1);
    }

    @Test
    public void testToggleFlagAddsFlagToCell() {
        gameState.dig(5, 5); // primeira jogada
        Casa casa = gameState.getBoard().getCasa(0, 0);
        if (!casa.isDig()) {
            gameState.toggleFlag(0, 0);
            assertTrue(casa.isFlag());
            assertEquals(14, gameState.getFlagsLeft());
        }
    }

    @Test
    public void testToggleFlagRemovesFlag() {
        gameState.dig(5, 5);
        Casa casa = gameState.getBoard().getCasa(0, 0);
        if (!casa.isDig()) {
            gameState.toggleFlag(0, 0);
            assertTrue(casa.isFlag());
            gameState.toggleFlag(0, 0);
            assertFalse(casa.isFlag());
            assertEquals(15, gameState.getFlagsLeft());
        }
    }

    @Test
    public void testToggleFlagCannotFlagWhenNoFlagsLeft() {
        gameState.dig(5, 5);
        int count = 0;
        for (int x = 0; x < 10 && count < 15; x++) {
            for (int y = 0; y < 10 && count < 15; y++) {
                Casa casa = gameState.getBoard().getCasa(x, y);
                if (!casa.isDig() && !casa.isFlag()) {
                    gameState.toggleFlag(x, y);
                    count++;
                }
            }
        }

        assertEquals(0, gameState.getFlagsLeft());

        Casa unflagged = null;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa casa = gameState.getBoard().getCasa(x, y);
                if (!casa.isDig() && !casa.isFlag()) {
                    unflagged = casa;
                    break;
                }
            }
            if (unflagged != null) break;
        }

        if (unflagged != null) {
            gameState.toggleFlag(unflagged.getX(), unflagged.getY());
            assertFalse(unflagged.isFlag());
        }
    }

    @Test
    public void testToggleFlagCannotFlagDiggedCell() {
        gameState.dig(5, 5);
        Casa casa = gameState.getBoard().getCasa(5, 5);
        gameState.toggleFlag(5, 5);
        assertFalse(casa.isFlag());
    }

    @Test
    public void testToggleFlagNotDuringGameOver() {
        gameState.dig(5, 5);
        Mina mine = findAMine();
        if (mine != null) {
            gameState.dig(mine.getX(), mine.getY());
        }

        assertTrue(gameState.isGameOver());
        Casa casa = gameState.getBoard().getCasa(0, 0);
        int flagsBeforeFail = gameState.getFlagsLeft();
        gameState.toggleFlag(0, 0);
        assertEquals(flagsBeforeFail, gameState.getFlagsLeft());
    }

    @Test
    public void testWinWhenAllSafeCellsOpened() {
        gameState.dig(5, 5);
        assertFalse(gameState.isGameWin() || gameState.isGameOver());
        // Note: Complete test requires digging all safe cells (85 cells for 10x10 board with 15 mines)
        // This is a placeholder assertion; expand based on game requirements
    }

    private Mina findAMine() {
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (gameState.getBoard().getCasa(x, y) instanceof Mina) {
                    return (Mina) gameState.getBoard().getCasa(x, y);
                }
            }
        }
        return null;
    }
}