package model;

public class GameState {
    private final Board board;
    private boolean firstMove = true;
    private boolean gameOver = false;
    private boolean gameWin = false;
    private int flagsLeft;
    private int openedSafeCells = 0;
    private final int totalMines;

    public int getTotalMines() {
        return totalMines;
    }

    public GameState(Board board, int totalMines) {
        this.board = board;
        this.totalMines = totalMines;
        this.flagsLeft = totalMines;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isFirstMove() {
        return firstMove;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameWin() {
        return gameWin;
    }

    public int getFlagsLeft() {
        return flagsLeft;
    }

    public int getOpenedSafeCells() {
        return openedSafeCells;
    }


    public void dig(int x, int y) {
        if (gameOver || gameWin) return;

        Casa current = board.getCasa(x, y);
        if (current.isDig() || current.isFlag()) return;


        if (firstMove) {
            board.placeMines(x, y);
            firstMove = false;
        }

        current.setDig(true);


        if (current instanceof Mina) {
            gameOver = true;
            return;
        }


        if (current instanceof CasaNormal normal) {
            openedSafeCells++;

            if (normal.getNumMinas() == 0) {
                board.nullRecursion(normal, x, y);

                 recalculateOpenedSafeCells();
            }
        }

        checkWinCondition();
    }

    public void toggleFlag(int x, int y) {
        if (gameOver || gameWin) return;

        Casa current = board.getCasa(x, y);
        if (current.isDig()) return; // cannot flag opened cell

        if (current.isFlag()) {
            current.setFlag(false);
            flagsLeft++;
        } else {
            if (flagsLeft <= 0) return;
            current.setFlag(true);
            flagsLeft--;
        }
    }

    private void recalculateOpenedSafeCells() {
        int count = 0;
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
                Casa c = board.getCasa(x, y);
                if (c.isDig() && c instanceof CasaNormal) count++;
            }
        }
        openedSafeCells = count;
    }

    // You have 10x10 board and 15 mines, so 85 safe cells
    private void checkWinCondition() {
        int totalSafeCells = 100 - totalMines;
        if (openedSafeCells >= totalSafeCells) {
            gameWin = true;
        }
    }
}