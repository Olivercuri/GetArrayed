import java.util.Scanner;

public class SafeInput {
    private static final Scanner in = new Scanner(System.in);

    /**
     * Prompts until the user enters an integer within the inclusive range.
     *
     * @param prompt message displayed to the user
     * @param low minimum accepted value
     * @param high maximum accepted value
     * @return the validated integer
     */
    public static int getRangedInt(String prompt, int low, int high) {
        int value;

        while (true) {
            System.out.print(prompt);

            if (in.hasNextInt()) {
                value = in.nextInt();
                in.nextLine(); // Consume the rest of the input line.

                if (value >= low && value <= high) {
                    return value;
                }

                System.out.println("Please enter a value from " + low + " to " + high + ".");
            } else {
                String badInput = in.nextLine();
                System.out.println("Invalid input: \"" + badInput
                        + "\". Please enter a whole number.");
            }
        }
    }
}
