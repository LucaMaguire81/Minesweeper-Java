package view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import control.GameController;
import control.DifficultyController;

import model.DifficultyModel;


public class GameTerminal {

    public static void main(String[] args) throws Exception {

        // Initialize terminal and screen
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setInitialTerminalSize(new TerminalSize(80, 25));
        Terminal terminal = factory.createTerminal();

        Screen screen = new com.googlecode.lanterna.screen.TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();

        try {
            Menu menu = new Menu(screen);
            int menuChoice = menu.show();

            if (menuChoice == 3 || menuChoice == -1) {
                screen.stopScreen();
                System.exit(0);
            }

            if (menuChoice == 1) {
                playGame(screen, DifficultyModel.MEDIUM);
            }

            if (menuChoice == 2) {
                DifficultyController difficultyController = new DifficultyController(screen);
                int difficultyChoice = difficultyController.show();

                if (difficultyChoice == DifficultyModel.CANCELLED) {
                    screen.stopScreen();
                    System.exit(0);
                }

                playGame(screen, difficultyChoice);
            }

        } finally {
            screen.stopScreen();
        }
    }


    private static void playGame(Screen screen, int difficulty) throws Exception {
        DifficultyModel model = new DifficultyModel();
        DifficultyModel.DifficultyLevel difficultyLevel = model.getDifficulty(difficulty);

        if (difficultyLevel == null) {
            return;
        }

        GameController gameController = new GameController(
                screen,
                difficultyLevel.getMines()
        );


        gameController.start();
    }
}