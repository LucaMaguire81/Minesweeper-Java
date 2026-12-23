package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class CasaNormalTest {

    private CasaNormal casa;

    @BeforeEach
    public void setUp() {
        casa = new CasaNormal(3, 4);
    }

    // Constructor tests
    @Test
    public void testCasaNormalConstructor() {
        assertEquals(3, casa.getX());
        assertEquals(4, casa.getY());
        assertEquals(0, casa.getNumMinas());
    }

    // numMinas tests
    @Test
    public void testGetNumMinasInitialValue() {
        assertEquals(0, casa.getNumMinas());
    }

    @Test
    public void testSetNumMinasAndGet() {
        casa.setNumMinas(5);
        assertEquals(5, casa.getNumMinas());
    }

    @Test
    public void testSetNumMinasMultipleTimes() {
        casa.setNumMinas(3);
        assertEquals(3, casa.getNumMinas());
        casa.setNumMinas(7);
        assertEquals(7, casa.getNumMinas());
        casa.setNumMinas(0);
        assertEquals(0, casa.getNumMinas());
    }

    @Test
    public void testSetNumMinasMaxValue() {
        casa.setNumMinas(8); // 8 is the maximum possible in Minesweeper
        assertEquals(8, casa.getNumMinas());
    }

    @Test
    public void testDigInitialValue() {
        assertFalse(casa.isDig());
    }

    @Test
    public void testSetDigTrue() {
        casa.setDig(true);
        assertTrue(casa.isDig());
    }

    @Test
    public void testSetDigFalse() {
        casa.setDig(true);
        casa.setDig(false);
        assertFalse(casa.isDig());
    }

    @Test
    public void testFlagInitialValue() {
        assertFalse(casa.isFlag());
    }

    @Test
    public void testSetFlagTrue() {
        casa.setFlag(true);
        assertTrue(casa.isFlag());
    }

    @Test
    public void testSetFlagFalse() {
        casa.setFlag(true);
        casa.setFlag(false);
        assertFalse(casa.isFlag());
    }

    @Test
    public void testGetCoordinates() {
        assertEquals(3, casa.getX());
        assertEquals(4, casa.getY());
    }

    @Test
    public void testSetCoordinates() {
        casa.setX(7);
        casa.setY(9);
        assertEquals(7, casa.getX());
        assertEquals(9, casa.getY());
    }

    @Test
    public void testCasaNormalWithAllPropertiesSet() {
        casa.setNumMinas(4);
        casa.setDig(true);
        casa.setFlag(false);
        casa.setX(5);
        casa.setY(6);

        assertEquals(4, casa.getNumMinas());
        assertTrue(casa.isDig());
        assertFalse(casa.isFlag());
        assertEquals(5, casa.getX());
        assertEquals(6, casa.getY());
    }

    @Test
    public void testMultipleCasasIndependent() {
        CasaNormal casa1 = new CasaNormal(0, 0);
        CasaNormal casa2 = new CasaNormal(5, 5);

        casa1.setNumMinas(3);
        casa2.setNumMinas(7);

        assertEquals(3, casa1.getNumMinas());
        assertEquals(7, casa2.getNumMinas());

        casa1.setDig(true);
        assertTrue(casa1.isDig());
        assertFalse(casa2.isDig());
    }
}