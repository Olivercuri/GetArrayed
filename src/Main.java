import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];

        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        System.out.println("The values in dataPoints are:");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.printf("The average of the random array dataPoints is: %.2f%n", average);

        int searchValue = SafeInput.getRangedInt(
                "Enter an integer to search for (1-100): ", 1, 100);

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                count++;
            }
        }
        System.out.println("The value " + searchValue
                + " was found " + count + " time(s) in dataPoints.");

        int secondSearchValue = SafeInput.getRangedInt(
                "Enter another integer to find its first position (1-100): ", 1, 100);

        boolean found = false;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == secondSearchValue) {
                System.out.println("The value " + secondSearchValue
                        + " was found at array index " + i + ".");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value " + secondSearchValue + " was not found in dataPoints.");
        }

        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in dataPoints is: " + min);
        System.out.println("The maximum value in dataPoints is: " + max);

        System.out.printf("Average of dataPoints is: %.2f%n", getAverage(dataPoints));
    }

    public static double getAverage(int values[]) {
        if (values == null || values.length == 0) {
            return 0.0;
        }

        int total = 0;
        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }

        return (double) total / values.length;
    }
}
