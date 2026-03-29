import java.util.Scanner;

public class Main {

    // 1️ Sum of squares
    // Time Complexity: O(n)
    // Explanation: Each recursive call reduces n by 1 → total n calls
    public static int sumOfSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumOfSquares(n - 1);
    }

    // 2 Sum of first n elements of array
    // Time Complexity: O(n)
    // Explanation: Each element is processed once recursively
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // 3 Sum of powers
    // Time Complexity: O(n)
    // Explanation: One recursive call per power
    public static int sumOfPowers(int b, int n) {
        if (n == 0) return 1;
        return (int)Math.pow(b, n) + sumOfPowers(b, n - 1);
    }

    // 4️ Print sequence in reverse WITHOUT arrays and loops
    // Time Complexity: O(n)
    // Explanation: Each element is processed once recursively
    public static void printReverse(int n, Scanner scanner) {
        if (n == 0) return;

        int x = scanner.nextInt();
        printReverse(n - 1, scanner);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // test 1
        System.out.println("Enter n for sum of squares:");
        int n1 = scanner.nextInt();
        System.out.println("Result: " + sumOfSquares(n1));

        // test 2
        System.out.println("Enter size of array:");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println("Sum: " + sumArray(arr, size));

        // test 3
        System.out.println("Enter base and n:");
        int b = scanner.nextInt();
        int n3 = scanner.nextInt();
        System.out.println("Result: " + sumOfPowers(b, n3));

        // test 4
        System.out.println("Enter n for reverse:");
        int n4 = scanner.nextInt();
        System.out.println("Enter elements:");
        printReverse(n4, scanner);

        scanner.close();
    }
}
