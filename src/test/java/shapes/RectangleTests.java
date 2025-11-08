package shapes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTests {
    private final Shape rectangle = new Rectangle(4, 5);

    @Test
    public void testThatCalculateAreaReturnsCorrectValue() {
        assertEquals(20.0, rectangle.calculateArea());
    }

    @Test
    public void testThatCalculateVolumeReturnsCorrectValue() {
        assertEquals(0.0, rectangle.calculateVolume());
    }
}