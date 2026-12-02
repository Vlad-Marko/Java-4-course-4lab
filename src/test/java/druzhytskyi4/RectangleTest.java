package druzhytskyi4;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class RectangleTest {

    private static final double DELTA = 1e-6;

    @Test
    void shouldCalculateAreaAndPerimeterForValidDimensions() {
        Rectangle rectangle = new Rectangle(3, 4);

        assertEquals(3 * 4, rectangle.getArea(), DELTA);
        assertEquals(2 * (3 + 4) , rectangle.getPerimeter(), DELTA);
    }

    @Test
    void shouldThrowExceptionForZeroOrNegativeRadius() {
        assertThrows(InvalidShapeException.class, () -> new Rectangle(0, 1));
        assertThrows(InvalidShapeException.class, () -> new Rectangle(5,-5.0));
    }
}
