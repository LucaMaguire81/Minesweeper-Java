package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class MinaTest {

    private Mina mina;

    @BeforeEach
    public void setUp() {
        mina = new Mina(2, 5);
    }

    @Test
    public void testMinaConstructor() {
        assertEquals(2, mina.getX());
        assertEquals(5, mina.getY());
        assertEquals(10, mina.getBomber()); // default value
    }

    @Test
    public void testGetBomberInitialValue() {
        assertEquals(10, mina.getBomber());
    }

    @Test
    public void testSetBomberAndGet() {
        mina.setBomber(8);
        assertEquals(8, mina.getBomber());
    }

    @Test
    public void testSetBomberMultipleTimes() {
        mina.setBomber(5);
        assertEquals(5, mina.getBomber());
        mina.setBomber(15);
        assertEquals(15, mina.getBomber());
        mina.setBomber(0);
        assertEquals(0, mina.getBomber());
    }

    @Test
    public void testDigInitialValue() {
        assertFalse(mina.isDig());
    }

    @Test
    public void testSetDigTrue() {
        mina.setDig(true);
        assertTrue(mina.isDig());
    }

    @Test
    public void testSetDigFalse() {
        mina.setDig(true);
        mina.setDig(false);
        assertFalse(mina.isDig());
    }

    @Test
    public void testFlagInitialValue() {
        assertFalse(mina.isFlag());
    }

    @Test
    public void testSetFlagTrue() {
        mina.setFlag(true);
        assertTrue(mina.isFlag());
    }

    @Test
    public void testSetFlagFalse() {
        mina.setFlag(true);
        mina.setFlag(false);
        assertFalse(mina.isFlag());
    }

    @Test
    public void testGetCoordinates() {
        assertEquals(2, mina.getX());
        assertEquals(5, mina.getY());
    }

    @Test
    public void testSetCoordinates() {
        mina.setX(7);
        mina.setY(9);
        assertEquals(7, mina.getX());
        assertEquals(9, mina.getY());
    }

    @Test
    public void testMinaIsCasa() {
        assertTrue(mina instanceof Casa);
    }

    @Test
    public void testMinaWithAllPropertiesSet() {
        mina.setBomber(7);
        mina.setDig(true);
        mina.setFlag(false);
        mina.setX(3);
        mina.setY(8);

        assertEquals(7, mina.getBomber());
        assertTrue(mina.isDig());
        assertFalse(mina.isFlag());
        assertEquals(3, mina.getX());
        assertEquals(8, mina.getY());
    }

    @Test
    public void testMultipleMinasIndependent() {
        Mina mina1 = new Mina(0, 0);
        Mina mina2 = new Mina(5, 5);

        mina1.setBomber(5);
        mina2.setBomber(12);

        assertEquals(5, mina1.getBomber());
        assertEquals(12, mina2.getBomber());

        mina1.setDig(true);
        assertTrue(mina1.isDig());
        assertFalse(mina2.isDig());
    }

    @Test
    public void testMinaFlaggedBeforeDig() {
        mina.setFlag(true);
        mina.setDig(false);
        assertTrue(mina.isFlag());
        assertFalse(mina.isDig());
    }

    @Test
    public void testMinaCanBeDigged() {
        mina.setDig(true);
        assertTrue(mina.isDig());
        assertEquals(10, mina.getBomber());
    }
}