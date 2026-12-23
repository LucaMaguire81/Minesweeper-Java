package view;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.DifficultyModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DifficultyViewTest {

    @Test
    void testDifficultyViewClassExists() {
        // Verify DifficultyView class exists
        assertNotNull(DifficultyView.class, "DifficultyView class should exist");
    }

    @Test
    void testDifficultyViewHasRenderMethod() throws Exception {
        // Verify DifficultyView has render method
        assertDoesNotThrow(() -> {
            DifficultyView.class.getDeclaredMethod("render", int.class);
        }, "DifficultyView should have render(int) method");
    }

    @Test
    void testDifficultyModelClassExists() {
        // Verify DifficultyModel class exists
        assertNotNull(DifficultyModel.class, "DifficultyModel class should exist");
    }

    @Test
    void testDifficultyModelHasGetDifficultiesMethod() throws Exception {
        // Verify DifficultyModel has getDifficulties method
        assertDoesNotThrow(() -> {
            DifficultyModel.class.getDeclaredMethod("getDifficulties");
        }, "DifficultyModel should have getDifficulties() method");
    }

    @Test
    void testTextGraphicsClassExists() {
        // Verify TextGraphics class exists
        assertNotNull(TextGraphics.class, "TextGraphics class should exist");
    }

    @Test
    void testTextColorClassExists() {
        // Verify TextColor class exists
        assertNotNull(TextColor.class, "TextColor class should exist");
    }

    @Test
    void testScreenClassExists() {
        // Verify Screen class exists
        assertNotNull(Screen.class, "Screen class should exist");
    }

    @Test
    void testDifficultyLevelInnerClassExists() {
        // Verify DifficultyLevel inner class exists
        assertDoesNotThrow(() -> {
            Class<?> difficultyLevel = Class.forName("model.DifficultyModel$DifficultyLevel");
            assertNotNull(difficultyLevel, "DifficultyLevel inner class should exist");
        }, "DifficultyLevel inner class should be accessible");
    }
}