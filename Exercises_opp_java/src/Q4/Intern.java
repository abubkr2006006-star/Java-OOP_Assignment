package Q4;

public class Intern extends Employee {

    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2;
    }
}
/*
 * The @Override annotation tells the compiler that a method is intended to
 * override a parent class method. It helps detect mistakes.
 */
