package view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.Board;
import model.Casa;
import model.CasaNormal;
import model.Mina;

public class GameView {
    private final Screen screen;

    public GameView(Screen screen) {
        this.screen = screen;
    }

    public void draw(Board board, int cursorX, int cursorY, int flagsLeft, int numMines) throws Exception {

        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // Blue background
        tg.setBackgroundColor(TextColor.ANSI.BLUE);
        tg.fill(' ');

        // Centre the board on the screen
        int screenWidth = screen.getTerminalSize().getColumns();
        int screenHeight = screen.getTerminalSize().getRows();

        int boardWidth = 10 + 10 * 4; // 4 leading characters + 10 cells of 4 characters each
        int boardHeight = 21;         // 21 rows, as in the original layout

        int startX = (screenWidth - boardWidth) / 2;
        int startY = (screenHeight - boardHeight) / 2;

        // Column header A to J
        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString(startX, startY, " -+ A + B + C + D + E + F + G + H + I + J +");

        // Rows
        for (int y = 0; y < 10; y++) {
            // Top border of the row
            tg.putString(startX, startY + 1 + y * 2, "  -+---+---+---+---+---+---+---+---+---+---+");

            StringBuilder line = new StringBuilder();
            line.append(y + 1);
            if (y + 1 < 10) line.append(" ");
            line.append(" |");

            for (int x = 0; x < 10; x++) {
                Casa c = board.getCasa(x, y);
                String cell;

                if (c.isFlag()) {
                    cell = " F ";
                } else if (c.isDig()) {
                    if (c instanceof Mina) {
                        cell = " ▮ ";
                    } else if (c instanceof CasaNormal normal) {
                        cell = (normal.getNumMinas() == 0) ? " Ø " : " " + normal.getNumMinas() + " ";
                    } else {
                        cell = "   ";
                    }
                } else {
                    cell = " a "; // hidden cell
                }

                // Highlight cursor
                if (x == cursorX && y == cursorY) {
                    cell = "[" + cell.trim() + "]";
                } else {
                    cell = " " + cell.trim() + " ";
                }

                line.append(cell).append("|");
            }

            tg.putString(startX, startY + 2 + y * 2, line.toString());
        }

        // Bottom border
        tg.putString(startX, startY + 21, " -+---+---+---+---+---+---+---+---+---+---+");

        // Extra info
        tg.putString(startX + 46, startY + 2, "Flags-" + flagsLeft + "/" + numMines);
        tg.putString(startX + 46, startY + 4, "f - drop flag");
        tg.putString(startX + 46, startY + 6, "d - dig ");

        screen.refresh();
    }

    public void drawEnd(boolean win) throws Exception {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.ANSI.WHITE);

        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        int y = height / 2;

        // Clear the whole line
        tg.putString(0, y, " ".repeat(width));

        String msg = win ? "You Won!" : "You Lost!";
        int x = (width - msg.length()) / 2;

        // Write the message
        tg.putString(x, y, msg);

        screen.refresh();
    }

}
