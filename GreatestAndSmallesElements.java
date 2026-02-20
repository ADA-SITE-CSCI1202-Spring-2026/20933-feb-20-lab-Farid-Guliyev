import java.util.Scanner;

public class GreatestAndSmallesElements {

    // Method to find minimum
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // Method to find maximum
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Method to return both min and max
    public static int[] findMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return new int[]{min, max};
    }

    public static void main(String[] args) {

        // ----- Command Line Input -----
        if (args.length > 0) {

            int[] numbers = new int[args.length];

            for (int i = 0; i < args.length; i++) {
                numbers[i] = Integer.parseInt(args[i]);
            }

            System.out.println("From Command Line:");
            System.out.println("Minimum: " + findMin(numbers));
            System.out.println("Maximum: " + findMax(numbers));

            int[] result = findMinMax(numbers);
            System.out.println("Both (Min, Max): " + result[0] + ", " + result[1]);
        }

        // ----- Scanner Input -----
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter number of elements: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number: ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nFrom Scanner Input:");
        System.out.println("Minimum: " + findMin(numbers));
        System.out.println("Maximum: " + findMax(numbers));

        int[] result = findMinMax(numbers);
        System.out.println("Both (Min, Max): " + result[0] + ", " + result[1]);

        scanner.close();
    }
}