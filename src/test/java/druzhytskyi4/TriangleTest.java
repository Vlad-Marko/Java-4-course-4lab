package druzhytskyi4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {

    private static final double DELTA = 1e-6;

    @Test
    void shouldCalculateAreaAndPerimeterForValidDimensions() {
        Triangle triangle = new Triangle(3,4,5);

        assertEquals(Math.sqrt(6 * (6 - 3) * (6 - 4) * (6 - 5)), triangle.getArea(), DELTA);
        assertEquals(12, triangle.getPerimeter(), DELTA);
    }

    @Test
    void shouldThrowExceptionForZeroOrNegativeRadius() {
        assertThrows(InvalidShapeException.class, () -> new Triangle(0.0, 5, 100));
        assertThrows(InvalidShapeException.class, () -> new Triangle(40,-5.0,2000));
        assertThrows(InvalidShapeException.class, () -> new Triangle(40,5.0,-2000));
        assertThrows(InvalidShapeException.class, () -> new Triangle(2.0, 3.0, 5.0));
    }


}
