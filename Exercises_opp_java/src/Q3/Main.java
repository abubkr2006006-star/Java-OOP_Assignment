package Q3;

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Abubakar", 20, 86);

        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
        System.out.println("Grade: " + s1.getGrade());

        if (s1.isPassing()) {
            System.out.println("Result: Passing");
        } else {
            System.out.println("Result: Failed");
        }

        s1.setGrade(91);

        System.out.println("New Grade: " + s1.getGrade());
    }
}
