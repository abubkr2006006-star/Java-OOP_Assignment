package Q5;

public class Main {

    public static Shape largest(Shape[] shapes) {

        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largestShape = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > largestShape.area()) {
                largestShape = shapes[i];
            }
        }

        return largestShape;
    }

    public static void main(String[] args) {

        Shape[] shapes = {

                new Circle(5),

                new Square(4),

                new Triangle(6, 8)

        };

        System.out.println("All Shapes:");

        for (int i = 0; i < shapes.length; i++) {

            System.out.println(
                    shapes[i].name() + " Area: " + shapes[i].area());
        }

        Shape result = largest(shapes);

        if (result != null) {
            System.out.println("\nLargest Shape: " + result.name());

            System.out.println("Largest Area: " + result.area());
        }
    }
}