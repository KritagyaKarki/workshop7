public class GradeCalculator {

    // Method to calculate average grade
    public static double calculateAverage(int[] grades) {
        if (grades.length == 0) {
            return 0;
        }

        int total = 0;
        for (int grade : grades) {
            total += grade;
        }

        return (double) total / grades.length;
    }
}
