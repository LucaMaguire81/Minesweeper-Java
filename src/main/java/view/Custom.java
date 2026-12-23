package view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

public class Custom {

    private final Screen screen;

    public Custom(Screen screen) {
        this.screen = screen;
    }

    public int[] show() throws Exception {

        TextGraphics tg = screen.newTextGraphics();

        int CursorPosition = 1;

        StringBuilder heightInput = new StringBuilder();
        StringBuilder widthInput = new StringBuilder();

        while (true) {

            screen.clear();

            tg.setForegroundColor(TextColor.ANSI.BLUE);
            tg.putString(10, 5, "CUSTOM SIZE");

            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(10, 8, (CursorPosition == 1 ? "> " : "  ") + "Height: " + heightInput.toString());
            tg.putString(10, 9, (CursorPosition == 2 ? "> " : "  ") + "Width:  " + widthInput.toString());

            screen.refresh();

            KeyStroke key = screen.readInput();

            if (key == null) continue;

            switch (key.getKeyType()) {

                case ArrowUp:

                    CursorPosition--;

                    if (CursorPosition <= 1) {
                        CursorPosition = 1;
                    }

                    break;

                case ArrowDown:

                    CursorPosition++;

                    if (CursorPosition >= 2) {
                        CursorPosition = 2;
                    }

                    break;

                case Escape:
                    return null;

                case ArrowLeft:
                    return null;

                case Enter:

                    if (!heightInput.isEmpty() && !widthInput.isEmpty()) {

                        int h = Integer.parseInt(heightInput.toString());
                        int w = Integer.parseInt(widthInput.toString());

                        if (h >= 10 && h <= 30 && w >= 10 && w <= 30) {

                            return new int[]{h, w};

                        }

                        else {

                            tg.putString(10, 12, "Invalid Format. Height and Width must be within 10 and 30");
                            screen.refresh();

                        }

                    }

                    break;

                case ArrowRight:

                    if (!heightInput.isEmpty() && !widthInput.isEmpty()) {

                        int h = Integer.parseInt(heightInput.toString());
                        int w = Integer.parseInt(widthInput.toString());

                        if (h >= 10 && h <= 30 && w >= 10 && w <= 30) {

                            return new int[]{h, w};

                        }

                        else {

                            tg.putString(10, 12, "Invalid Format. Height and Width must be within 10 and 30");
                            screen.refresh();

                        }

                    }

                break;

                case Character:

                    char c = key.getCharacter();

                    if (Character.isDigit(c)) {

                        if (CursorPosition == 1) heightInput.append(c);
                        else widthInput.append(c);

                    }

                    break;

                case Backspace:

                    if (CursorPosition == 1 && heightInput.length() > 0)
                        heightInput.deleteCharAt(heightInput.length() - 1);

                    else if (CursorPosition == 2 && widthInput.length() > 0)
                        widthInput.deleteCharAt(widthInput.length() - 1);

                    break;

                default:

                    break;

            }

        }

    }

}