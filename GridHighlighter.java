import java.util.*;
public class GridHighlighter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size (for NxN array): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int N = sc.nextInt();
        if (N <= 0) {
            System.out.println("Invalid size.");
            return;
        }
        int[][] arr = new int[N][N];
        Random r = new Random();
        System.out.println("\nGenerated 2D array:\n");
        System.out.print("    ");
        for (int i = 0; i < N; i++) {
            System.out.printf("%02d ", i);
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.printf("%02d | ", i);
            for (int j = 0; j < N; j++) {
                int even = r.nextInt(10) * 2 + 2; // random even 2–20
                arr[i][j] = even;
                System.out.printf("%2d ", even);
            }
            System.out.println();
        }
        System.out.print("\nEnter a number to highlight (even number 2–20): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }
        int X = sc.nextInt();
        if (X < 2 || X > 20 || X % 2 != 0) {
            System.out.println("Invalid even number.");
            return;
        }
        System.out.println("\nArray with " + X + " highlighted:\n");

        System.out.print("    ");
        for (int i = 0; i < N; i++) {
            System.out.printf("%02d ", i);
        }
        System.out.println();
        int count = 0;
        for (int i = 0; i < N; i++) {
            System.out.printf("%02d | ", i);
            for (int j = 0; j < N; j++) {
                if (arr[i][j] == X) {
                    System.out.printf("[%d] ", X);
                    count++;
                } else {
                    System.out.printf("%2d  ", arr[i][j]);
                }
            }
            System.out.println();
        }

        System.out.println("\nNumber " + X + " appeared " + count + " time(s)");
    }
}
