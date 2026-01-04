package eletjatek.test;

import eletjatek.model.GameStructure;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameStructureTest {

    @Test
    public void testClearResetsAllCells() {
        GameStructure grid = new GameStructure();
        grid.toggleCell(5, 5);
        grid.toggleCell(10, 10);

        grid.clear();
        for (int r = 0; r < grid.getRows(); r++) {
            for (int c = 0; c < grid.getCols(); c++) {
                assertFalse(grid.getCell(r, c).isAlive());
            }
        }
    }

    @Test
    public void testToggleCell() {
        GameStructure grid = new GameStructure();
        assertFalse(grid.getCell(3, 3).isAlive());
        grid.toggleCell(3, 3);
        assertTrue(grid.getCell(3, 3).isAlive());
    }

    @Test
    public void testStepOscillatorBlinker() {
        GameStructure grid = new GameStructure();

        grid.toggleCell(10, 10);
        grid.toggleCell(10, 11);
        grid.toggleCell(10, 12);

        grid.step();

        assertTrue(grid.getCell(9, 11).isAlive());
        assertTrue(grid.getCell(10, 11).isAlive());
        assertTrue(grid.getCell(11, 11).isAlive());

        assertFalse(grid.getCell(10, 10).isAlive());
        assertFalse(grid.getCell(10, 12).isAlive());
    }
}
