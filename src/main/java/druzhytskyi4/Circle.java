package druzhytskyi4;

public class Circle implements Shape{

    private double radius;

    public Circle(double radius) {
        if (radius <= 0){
            throw new InvalidShapeException("Радіус менше 0. недопустиме значення.");
        }
        this.radius = radius;

    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
