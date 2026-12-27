package week6;

/**
 * Represents a student with name and age.
 */
public class Student {
    private String name;
    private int age;

    /**
     * Constructor to create a Student.
     * @param name Student name
     * @param age Student age
     */
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Gets the student's name.
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the student's age.
     * @return age
     */
    public int getAge() {
        return age;
    }
}