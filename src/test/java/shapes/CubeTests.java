package shapes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CubeTests {
    private final Shape cube = new Cube(3);
    @Test
    public void testThatCalculateAreaReturnsCorrectValue(){
        assertEquals(54.0, cube.calculateArea());
    }

    @Test
    public void testThatCalculateVolumeReturnsCorrectValue(){
        assertEquals(27.0, cube.calculateVolume());
    }
}