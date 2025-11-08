package shapes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CylinderTests {
    private final Shape cylinder = new Cylinder(3, 5);

    @Test
    public void testThatCalculateAreaReturnsCorrectValue() {
        double expected = 2 * Math.PI * 3 * (3 + 5);
        assertEquals(expected, cylinder.calculateArea(), 0.0001);
    }

    @Test
    public void testThatCalculateVolumeReturnsCorrectValue() {
        double expected = Math.PI * Math.pow(3, 2) * 5;
        assertEquals(expected, cylinder.calculateVolume(), 0.0001);
    }
}