package druzhytskyi4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    private static final double DELTA = 1e-6;

    @Test
    void shouldCalculateAreaAndPerimeterForValidRadius() {
        Circle circle = new Circle(3.0);

        assertEquals(Math.PI * 9.0, circle.getArea(), DELTA);
        assertEquals(2.0 * Math.PI * 3.0, circle.getPerimeter(), DELTA);
    }

    @Test
    void shouldThrowExceptionForZeroOrNegativeRadius() {
        assertThrows(InvalidShapeException.class, () -> new Circle(0.0));
        assertThrows(InvalidShapeException.class, () -> new Circle(-5.0));
    }
}