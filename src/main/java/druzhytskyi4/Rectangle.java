package druzhytskyi4;

public class Rectangle  implements Shape{
    private double width;

    private double height;

    public Rectangle(double width, double height) {
        if(width <= 0 || height <= 0){
            throw new InvalidShapeException("Сторона менша за 0. недопустиме значення");
        }
        this.width = width;
        this.height = height;
        // тут має бути ваш код
    }

    @Override
    public double getArea() {
        // тут має бути ваш код
        return width * height;
    }

    @Override
    public double getPerimeter() {
        // тут має бути ваш код
        return 2 * (width + height);
    }

}
