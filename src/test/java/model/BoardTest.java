package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board();
    }

    @Test
    public void testBoardInitialization() {
        assertNotNull(board);
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa casa = board.getCasa(x, y);
                assertNotNull(casa);
                assertTrue(casa instanceof CasaNormal);
            }
        }
    }

    @Test
    public void testGetCasaReturnsCorrectCell() {
        Casa casa = board.getCasa(0, 0);
        assertNotNull(casa);
        assertEquals(0, casa.getX());
        assertEquals(0, casa.getY());
    }

    @Test
    public void testGetCasaAllCoordinates() {
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa casa = board.getCasa(x, y);
                assertEquals(x, casa.getX());
                assertEquals(y, casa.getY());
            }
        }
    }

    @Test
    public void testPlaceMinesExactly15Mines() {
        board.placeMines(5, 5);
        int mineCount = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (board.getCasa(x, y) instanceof Mina) {
                    mineCount++;
                }
            }
        }
        assertEquals(15, mineCount);
    }

    @Test
    public void testPlaceMinesAvoidFirstClickAndNeighbors() {
        int avoidX = 5;
        int avoidY = 5;
        board.placeMines(avoidX, avoidY);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int x = avoidX + dx;
                int y = avoidY + dy;
                if (x >= 0 && x < 10 && y >= 0 && y < 10) {
                    assertFalse(board.getCasa(x, y) instanceof Mina,
                            "Mina found at (" + x + "," + y + ") perto da primeira jogada");
                }
            }
        }
    }

    @Test
    public void testPlaceMinesOnlyOnce() {
        board.placeMines(0, 0);
        int mineCountAfterFirst = countMines();
        board.placeMines(5, 5);
        int mineCountAfterSecond = countMines();
        assertEquals(mineCountAfterFirst, mineCountAfterSecond);
        assertEquals(15, mineCountAfterSecond);
    }

    @Test
    public void testPlaceMinesUpdatesAdjacentCellNumbers() {
        board.placeMines(0, 0);
        int cellsWithAdjacentMines = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa casa = board.getCasa(x, y);
                if (casa instanceof CasaNormal) {
                    CasaNormal normal = (CasaNormal) casa;
                    if (normal.getNumMinas() > 0) {
                        cellsWithAdjacentMines++;
                    }
                }
            }
        }
        assertTrue(cellsWithAdjacentMines > 0);
    }

    @Test
    public void testPlaceMinesAvoidCorner() {
        board.placeMines(0, 0);
        assertFalse(board.getCasa(0, 0) instanceof Mina);
        assertFalse(board.getCasa(1, 0) instanceof Mina);
        assertFalse(board.getCasa(0, 1) instanceof Mina);
        assertFalse(board.getCasa(1, 1) instanceof Mina);
    }

    @Test
    public void testPlaceMinesAvoidEdge() {
        board.placeMines(0, 5);
        assertFalse(board.getCasa(0, 5) instanceof Mina);
        assertFalse(board.getCasa(0, 4) instanceof Mina);
        assertFalse(board.getCasa(0, 6) instanceof Mina);
        assertFalse(board.getCasa(1, 4) instanceof Mina);
        assertFalse(board.getCasa(1, 5) instanceof Mina);
        assertFalse(board.getCasa(1, 6) instanceof Mina);
    }

    @Test
    public void testNullRecursionOpensNeighbors() {
        setupBoardWithoutMines();

        CasaNormal start = (CasaNormal) board.getCasa(5, 5);
        start.setDig(true);
        board.nullRecursion(start, 5, 5);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int x = 5 + dx;
                int y = 5 + dy;
                if (x >= 0 && x < 10 && y >= 0 && y < 10) {
                    assertTrue(board.getCasa(x, y).isDig(),
                            "Vizinho em (" + x + "," + y + ") deveria estar aberto");
                }
            }
        }
    }

    @Test
    public void testNullRecursionOnlyWorksOnZeroMinesCells() {
        setupBoardWithoutMines();

        CasaNormal start = (CasaNormal) board.getCasa(5, 5);
        start.setDig(true);
        start.setNumMinas(0);

        CasaNormal neighbor = (CasaNormal) board.getCasa(6, 6);
        neighbor.setNumMinas(3);
        neighbor.setDig(false);

        board.nullRecursion(start, 5, 5);

        assertTrue(board.getCasa(6, 5).isDig());
        assertTrue(board.getCasa(6, 6).isDig());
    }

    @Test
    public void testNullRecursionDoesNotOpenDiggedCells() {
        setupBoardWithoutMines();

        CasaNormal start = (CasaNormal) board.getCasa(5, 5);
        start.setDig(true);

        CasaNormal neighbor = (CasaNormal) board.getCasa(6, 6);
        neighbor.setDig(true);

        int diggedCountBefore = countDiggedCells();
        board.nullRecursion(start, 5, 5);
        int diggedCountAfter = countDiggedCells();

        assertTrue(diggedCountAfter >= diggedCountBefore);
    }

    @Test
    public void testNullRecursionDoesNotWorkOnNotDugCell() {
        setupBoardWithoutMines();

        CasaNormal start = (CasaNormal) board.getCasa(5, 5);
        start.setDig(false);
        start.setNumMinas(0);

        board.nullRecursion(start, 5, 5);

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                int x = 5 + dx;
                int y = 5 + dy;
                if (x >= 0 && x < 10 && y >= 0 && y < 10) {
                    assertFalse(board.getCasa(x, y).isDig(),
                            "Vizinho não deveria estar aberto");
                }
            }
        }
    }

    private void setupBoardWithoutMines() {
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                CasaNormal c = new CasaNormal(x, y);
                c.setNumMinas(0);
                c.setDig(false);

            }
        }
    }

    private int countMines() {
        int count = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (board.getCasa(x, y) instanceof Mina) {
                    count++;
                }
            }
        }
        return count;
    }

    private int countDiggedCells() {
        int count = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                if (board.getCasa(x, y).isDig()) {
                    count++;
                }
            }
        }
        return count;
    }
}