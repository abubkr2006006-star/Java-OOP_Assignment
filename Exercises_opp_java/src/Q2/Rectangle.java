// A constructor is a special method used to initialize objects when they are
// created.
// Two differences:
// A constructor has the same name as the class, while an ordinary method can
// have any valid name.
// A constructor has no return type, while an ordinary method has a return type
// or void.

public class Rectangle {

    double width;
    double height;

    public Rectangle() {
        this(1, 1);
    }

    public Rectangle(double side) {
        this(side, side);
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    public void scale(double fx, double fy) {
        width *= fx;
        height *= fy;
    }

}
