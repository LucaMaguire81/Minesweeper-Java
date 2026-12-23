package view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.DifficultyModel;


public class DifficultyView {

    private final Screen screen;
    private final DifficultyModel model;
    private TextGraphics textGraphics;

    // UI Constants
    private static final int BOX_WIDTH = 40;
    private static final int BOX_HEIGHT = 8;
    private static final String TITLE = "== DIFFICULTY ==";

    public DifficultyView(Screen screen, DifficultyModel model) {
        this.screen = screen;
        this.model = model;
        this.textGraphics = screen.newTextGraphics();
    }


    public void render(int cursorPosition) throws Exception {
        screen.clear();
        drawBackground();
        drawBox();
        drawTitle();
        drawOptions(cursorPosition);
        screen.refresh();
    }


    private void drawBackground() {
        textGraphics.setBackgroundColor(TextColor.ANSI.BLUE);
        textGraphics.fill(' ');
    }

    private void drawBox() {
        int[] boxCoords = calculateBoxCoordinates();
        int startX = boxCoords[0];
        int startY = boxCoords[1];
        int endX = boxCoords[2];
        int endY = boxCoords[3];

        // Draw horizontal lines
        for (int x = startX; x <= endX; x++) {
            textGraphics.putString(x, startY, "-");
            textGraphics.putString(x, endY, "-");
        }

        // Draw vertical lines
        for (int y = startY; y <= endY; y++) {
            textGraphics.putString(startX, y, "|");
            textGraphics.putString(endX, y, "|");
        }

        // Draw corners
        textGraphics.putString(startX, startY, "+");
        textGraphics.putString(endX, startY, "+");
        textGraphics.putString(startX, endY, "+");
        textGraphics.putString(endX, endY, "+");
    }


    private void drawTitle() {
        int[] boxCoords = calculateBoxCoordinates();
        int startX = boxCoords[0];
        int startY = boxCoords[1];

        int titleX = startX + (BOX_WIDTH - TITLE.length()) / 2;
        int titleY = startY - 2;

        textGraphics.setForegroundColor(TextColor.ANSI.WHITE);
        textGraphics.putString(titleX, titleY, TITLE);
    }


    private void drawOptions(int cursorPosition) {
        int[] boxCoords = calculateBoxCoordinates();
        int startX = boxCoords[0];
        int startY = boxCoords[1];
        int optionX = startX + 2;

        DifficultyModel.DifficultyLevel[] difficulties = model.getDifficulties();

        for (int i = 0; i < difficulties.length; i++) {
            boolean isSelected = cursorPosition == i + 1;
            textGraphics.setForegroundColor(
                    isSelected ? TextColor.ANSI.YELLOW : TextColor.ANSI.WHITE
            );

            String prefix = isSelected ? "> " : "  ";
            String optionText = prefix + (i + 1) + " - " + difficulties[i].toString();

            textGraphics.putString(optionX, startY + 2 + i, optionText);
        }
    }


    private int[] calculateBoxCoordinates() {
        int screenWidth = screen.getTerminalSize().getColumns();
        int screenHeight = screen.getTerminalSize().getRows();
        int startX = (screenWidth - BOX_WIDTH) / 2;
        int startY = (screenHeight - BOX_HEIGHT) / 2;
        int endX = startX + BOX_WIDTH;
        int endY = startY + BOX_HEIGHT;

        return new int[]{startX, startY, endX, endY};
    }
}