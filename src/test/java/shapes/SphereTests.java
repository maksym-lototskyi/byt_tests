package shapes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SphereTests {
    private final Shape sphere = new Sphere(5);

    @Test
    public void testThatCalculateAreaReturnsCorrectValue() {
        double expected = 4 * Math.PI * Math.pow(5, 2);
        assertEquals(expected, sphere.calculateArea(), 0.0001);
    }

    @Test
    public void testThatCalculateVolumeReturnsCorrectValue() {
        double expected = (4.0 / 3.0) * Math.PI * Math.pow(5, 3);
        assertEquals(expected, sphere.calculateVolume(), 0.0001);
    }
}