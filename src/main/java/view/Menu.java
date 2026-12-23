package view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

public class Menu {

    private final Screen screen;
    private final String[] options = {"Play", "Difficulty", "Exit"};

    public Menu(Screen screen) {
        this.screen = screen;
    }

    public int show() throws Exception {

        int CursorPosition = 1;
        TextGraphics tg = screen.newTextGraphics();

        while (true) {

            screen.clear();

            // fundo
            tg.setBackgroundColor(TextColor.ANSI.BLUE);
            tg.fill(' ');

            // centrar a caixa
            int boxWidth = 28;
            int boxHeight = 6;

            int screenWidth = screen.getTerminalSize().getColumns();
            int screenHeight = screen.getTerminalSize().getRows();

            int startX = (screenWidth - boxWidth) / 2;
            int startY = (screenHeight - boxHeight) / 2;

            int endX = startX + boxWidth;
            int endY = startY + boxHeight;

            // titulo centrado em relação à caixa
            String title = "== MINESWEEPER ==";
            int titleX = startX + (boxWidth - title.length()) / 2;
            int titleY = startY - 2;

            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(titleX, titleY, title);

            for (int x = startX; x <= endX; x++) {
                tg.putString(x, startY, "-");
                tg.putString(x, endY, "-");
            }

            for (int y = startY; y <= endY; y++) {
                tg.putString(startX, y, "|");
                tg.putString(endX, y, "|");
            }

            tg.putString(startX, startY, "+");
            tg.putString(endX, startY, "+");
            tg.putString(startX, endY, "+");
            tg.putString(endX, endY, "+");

            // Centrar texto dentro da caixa
            int optionX = startX + 4;

            tg.setForegroundColor(CursorPosition == 1 ? TextColor.ANSI.YELLOW : TextColor.ANSI.WHITE);
            tg.putString(optionX, startY + 2, (CursorPosition == 1 ? "> " : "  ") + "1 - Play");

            tg.setForegroundColor(CursorPosition == 2 ? TextColor.ANSI.YELLOW : TextColor.ANSI.WHITE);
            tg.putString(optionX, startY + 3, (CursorPosition == 2 ? "> " : "  ") + "2 - Difficulty");

            tg.setForegroundColor(CursorPosition == 3 ? TextColor.ANSI.YELLOW : TextColor.ANSI.WHITE);
            tg.putString(optionX, startY + 4, (CursorPosition == 3 ? "> " : "  ") + "3 - Exit");

            screen.refresh();

            KeyStroke key = screen.readInput();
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