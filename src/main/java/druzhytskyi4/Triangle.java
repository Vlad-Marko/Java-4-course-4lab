package druzhytskyi4;

public class Triangle implements Shape{

    private double a,b,c;

    public Triangle(double a, double b, double c) {
        if(a <= 0 || b <= 0 || c <= 0){
            throw new InvalidShapeException("Сторона менша за 0. недопустиме значення");
        } else if (a + b < c) {
            throw new InvalidShapeException("Сума катетів менша за гіпотенузу (c). недопустиме значення");

        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double getArea() {
        double p = getPerimeter() / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double getPerimeter() {
        // тут має бути ваш код
        return a + b + c;
    }
}
