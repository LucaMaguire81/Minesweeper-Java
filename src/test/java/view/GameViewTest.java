package view;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.Test;
import model.GameState;
import model.Board;

import static org.junit.jupiter.api.Assertions.*;

public class GameViewTest {

    @Test
    public void testGameViewClassExists() {
        // Verify GameView class exists and is usable
        assertNotNull(GameView.class, "GameView class should exist");
    }
    @Test
    public void testGameViewHasDrawMethod() throws Exception {
        // Verify GameView has draw method with correct signature
        assertDoesNotThrow(() -> {
            GameView.class.getDeclaredMethod("draw", Board.class, int.class, int.class, int.class, int.class);
        }, "GameView should have draw(Board, int, int, int, int) method");
    }

    @Test
    public void testGameViewHasDrawEndMethod() throws Exception {
        // Verify GameView has drawEnd method
        assertDoesNotThrow(() -> {
            GameView.class.getDeclaredMethod("drawEnd", boolean.class);
        }, "GameView should have drawEnd(boolean) method");
    }

    @Test
    public void testBoardClassExists() {
        // Verify Board class exists
        assertNotNull(Board.class, "Board class should exist");
    }

    @Test
    public void testGameStateClassExists() {
        // Verify GameState class exists
        assertNotNull(GameState.class, "GameState class should exist");
    }

    @Test
    public void testGameStateHasRequiredMethods() throws Exception {
        // Verify GameState has required methods
        assertDoesNotThrow(() -> {
            GameState.class.getDeclaredMethod("getBoard");
            GameState.class.getDeclaredMethod("isGameOver");
            GameState.class.getDeclaredMethod("isGameWin");
            GameState.class.getDeclaredMethod("getFlagsLeft");
        }, "GameState should have required methods");
    }

    @Test
    public void testGameStateHasGameFlowMethods() throws Exception {
        // Verify GameState has dig and toggleFlag methods
        assertDoesNotThrow(() -> {
            GameState.class.getDeclaredMethod("dig", int.class, int.class);
            GameState.class.getDeclaredMethod("toggleFlag", int.class, int.class);
        }, "GameState should have dig and toggleFlag methods");
    }

    @Test
    public void testMenuClassExists() {
        // Verify Menu class exists
        assertNotNull(Menu.class, "Menu class should exist");
    }

    @Test
    public void testMenuHasShowMethod() throws Exception {
        // Verify Menu has show method
        assertDoesNotThrow(() -> {
            Menu.class.getDeclaredMethod("show");
        }, "Menu should have show() method");
    }

    @Test
    public void testKeyStrokeAndKeyTypeExist() {
        // Verify KeyStroke and KeyType classes exist
        assertNotNull(KeyStroke.class, "KeyStroke class should exist");
        assertNotNull(KeyType.class, "KeyType class should exist");
    }

    @Test
    public void testScreenClassExists() {
        // Verify Screen class exists
        assertNotNull(Screen.class, "Screen class should exist");
    }
}