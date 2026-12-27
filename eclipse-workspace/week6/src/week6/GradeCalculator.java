package week6;

/**
 * Calculates average grades for students.
 */
public class GradeCalculator {

    /**
     * Calculates the average of an array of grades.
     * @param grades Array of grade scores
     * @return Average score
     */
    public double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) return 0.0;
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }
}