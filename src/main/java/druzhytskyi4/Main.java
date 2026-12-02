package druzhytskyi4;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    Circle circle = new Circle(3);
    Rectangle rectangle = new Rectangle(3,4);
    Triangle triangle = new Triangle(3,4,5);
        System.out.println(circle.getArea());
        System.out.println(circle.getPerimeter());
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());
        System.out.println(triangle.getArea());
        System.out.println(triangle.getPerimeter());

        //2 завдання
        try {
            Circle circle2 = new Circle(-1);
            Rectangle rectangle2 = new Rectangle(-1,4);
            Triangle triangle2 = new Triangle(3,3,5);
        } catch (InvalidShapeException e) {
            System.out.println(e.getMessage());
        }
        try {
            Rectangle rectangle2 = new Rectangle(-1,4);
        } catch (InvalidShapeException e) {
            System.out.println(e.getMessage());
        }
        try {

            Triangle triangle2 = new Triangle(3,-3,5);
        } catch (InvalidShapeException e) {
            System.out.println(e.getMessage());
        }

    }
}
