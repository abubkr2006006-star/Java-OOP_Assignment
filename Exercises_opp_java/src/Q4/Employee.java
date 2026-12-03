package Q4;
/* (A)
tatic field belongs to the class and is shared by all objects.
Instance field belongs to each object and has a separate value for every object.
Example:
static int studentCount;
String studentName;*/

/* (B)
The keyword super is used to refer to the parent class.
- In a constructor, super() calls the parent constructor.
- In a method, super can call a parent class method.
Constructor ... super(name, salary);
Method ... super.monthlyPay();
*/

public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay() {
        return baseSalary;
    }

    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}