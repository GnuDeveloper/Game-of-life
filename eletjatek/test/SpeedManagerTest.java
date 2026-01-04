package eletjatek.test;

import eletjatek.controller.SpeedManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpeedManagerTest {

    @Test
    public void testSliderSetsCorrectSpeed() {
        SpeedManager sm = new SpeedManager(1, 500, 200);
        sm.setSpeedFromSlider(300);
        assertEquals(sm.getMax() - 300, sm.getDelay());
    }

    @Test
    public void testStartSpeedAndRange() {
        SpeedManager sm = new SpeedManager(5, 400, 100);
        assertEquals(100, sm.getStartSpeed());
        assertEquals(5, sm.getMin());
        assertEquals(400, sm.getMax());
    }
}
