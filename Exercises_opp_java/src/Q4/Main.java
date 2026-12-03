package Q4;

public class Main {

    public static void main(String[] args) {

        Employee e1 = new Employee("Abubakr", 2000);

        Manager m1 = new Manager("Ali", 3000, 1000);

        Intern i1 = new Intern("Omar", 2000);

        System.out.println("Employee:");
        e1.describe();

        System.out.println("\nManager:");
        m1.describe();

        System.out.println("\nIntern:");
        i1.describe();
    }
}
