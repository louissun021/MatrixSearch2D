import java.util.Scanner;

/**
 * The BinarySearch2D program searches for a target value in a 2D sorted array 
 * using a modified binary search approach.
 *
 * @author Luyi Sun
 * @version Java 11/VSCode
 * @since 2025-04-04
 */

public class BinarySearch2D {

    /**
     * This method accepts a single parameter of a 2D array of integers.
     *
     * @param matrix the 2D integer array to display
     */
    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    /**
     * This method performs binary search on a 2D array. 
     *
     * @param matrix the 2D sorted array of integers
     * @param target the integer value user wants to search
     * @return true if the target is found, return false if it is not found
     */
    public static boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length; // number of rows
        int cols = matrix[0].length; // number of columns
        int left = 0;//start
        int right = rows * cols - 1;//last
        boolean found = false;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int row = mid / cols;
            int col = mid % cols;
            int midValue = matrix[row][col];

            if (midValue < target) {
                left = mid + 1;
            } else if (midValue > target) {
                right = mid - 1;
            } else {
                found = true;
                break;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        // assumption: at least 4 rows and 4 columns, should works beyond 4x4 arrays
        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60},
            {65, 70, 80, 90},
        };

        System.out.println("Here's the matrix ");
        displayMatrix(matrix);

        Scanner scanner = new Scanner(System.in);
        int key = 0;
        boolean validInput = false;

        // input validation
        while (!validInput) {
            System.out.print("\nPlease enter an integer to search: ");
            if (scanner.hasNextInt()) {
                key = scanner.nextInt();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                String junk = scanner.next(); 
            }
        }

        // display result
        boolean found = searchMatrix(matrix, key);
        if (found) {
            System.out.println("Value found in the matrix.");
        } else {
            System.out.println("Value not found in the matrix.");
        }

        scanner.close();
    }
}
