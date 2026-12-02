package druzhytskyi4;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShapeIntegrationTest {

    private static final double DELTA = 1e-6;

    @Test
    void shouldProcessValidShapesAndRejectInvalidShapeInOneScenario() {
        List<Shape> shapes = List.of(
                new Circle(2.0),
                new Rectangle(4.0, 5.0),
                new Triangle(3.0, 4.0, 5.0)
        );

        double totalArea = shapes.stream().mapToDouble(Shape::getArea).sum();
        double totalPerimeter = shapes.stream().mapToDouble(Shape::getPerimeter).sum();

        double expectedArea = (Math.PI * 4.0) + 20.0 + 6.0;
        double expectedPerimeter = (2.0 * Math.PI * 2.0) + 18.0 + 12.0;

        assertEquals(expectedArea, totalArea, DELTA);
        assertEquals(expectedPerimeter, totalPerimeter, DELTA);


        assertThrows(InvalidShapeException.class, () -> new Triangle(1.0, 2.0, 10.0));
        assertThrows(InvalidShapeException.class, () -> new Rectangle( -2.0, 10.0));
    }
}