public class Main {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        Rectangle r2 = new Rectangle(5);

        Rectangle r3 = new Rectangle(6, 4);

        System.out.println("Rectangle 1");
        System.out.println("Area: " + r1.area());
        System.out.println("Perimeter: " + r1.perimeter());

        System.out.println("\nRectangle 2");
        System.out.println("Area: " + r2.area());
        System.out.println("Perimeter: " + r2.perimeter());

        System.out.println("\nRectangle 3");
        System.out.println("Area: " + r3.area());
        System.out.println("Perimeter: " + r3.perimeter());

        r3.scale(2);

        System.out.println("\nAfter Scaling");
        System.out.println("Area: " + r3.area());
    }
}