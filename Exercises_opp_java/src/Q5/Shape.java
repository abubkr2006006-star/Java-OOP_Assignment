package Q5;

/* (A)
Method Overloading:
- Same method name with different parameters.
- Resolved at compile time.
Example:
void print(int x) {}
void print(String x) {}

Method Overriding:
- A child class provides a new implementation of a parent method.
- Resolved at runtime.
Example:
@Override
public double area() {
    return 100;
}
*/
public class Shape {
    public double area() {
        return 0;
    }

    public String name() {
        return "Shape";
    }
}
