package eletjatek.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

import eletjatek.model.Cell;

public class CellTest {

    @Test
    public void testCellInitialState() {
        Cell c = new Cell(5, 10, true);
        assertTrue(c.isAlive());
        assertEquals(5, c.getRow());
        assertEquals(10, c.getCol());
    }

    @Test
    public void testToggleChangesState() {
        Cell c = new Cell(0, 0, false);
        c.toggle();
        assertTrue(c.isAlive());
        c.toggle();
        assertFalse(c.isAlive());
    }

    @Test
    public void testSetAliveWorks() {
        Cell c = new Cell(0, 0, false);
        c.setAlive(true);
        assertTrue(c.isAlive());
    }
}
