// Practical 6: Operations on 1D and Multi-Dimensional (2D) Arrays

public class P06_OneDAndMultiDArrays {
    public static void main(String[] args) {
        // 1D Array operations: traverse, sum, search
        int[] arr = {10, 20, 30, 40, 50};
        int sum = 0;
        int target = 30;
        boolean found = false;

        System.out.print("1D Array elements: ");
        for (int val : arr) {
            System.out.print(val + " ");
            sum += val;
            if (val == target) {
                found = true;
            }
        }
        System.out.println("\nSum of 1D array: " + sum);
        System.out.println("Element " + target + " found? " + found);

        // 2D Array operations: display and row sums
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("\n2D Array (Matrix):");
        for (int i = 0; i < matrix.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
                rowSum += matrix[i][j];
            }
            System.out.println(" | Row " + (i + 1) + " sum = " + rowSum);
        }
    }
}
