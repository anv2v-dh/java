package week6;
/**
 * Main class for the Student Management System.
 */
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Arnav", 20);
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());

        GradeCalculator gc = new GradeCalculator();
        System.out.println("Average Grade: " + gc.calculateAverage(new double[]{80, 90, 85}));
    }
}