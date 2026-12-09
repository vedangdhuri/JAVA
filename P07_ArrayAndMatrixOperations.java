// Practical 7: 1D & 2D Arrays (Max/Second Max, Sort Names, Matrix Addition, 3x3 Multiplication)

import java.util.Arrays;

public class P07_ArrayAndMatrixOperations {
    public static void main(String[] args) {
        // a) Maximum and Second Maximum without duplicates
        int[] nums = {12, 45, 7, 45, 32, 19};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int n : nums) {
            if (n > max) {
                secondMax = max;
                max = n;
            } else if (n > secondMax && n != max) {
                secondMax = n;
            }
        }
        System.out.println("a) Max = " + max + ", Second Max = " + secondMax);

        // b) Sort names in Ascending Order
        String[] names = {"Zoya", "Aman", "Riya", "Karan"};
        Arrays.sort(names);
        System.out.println("b) Sorted names: " + Arrays.toString(names));

        // c) Addition of two matrices
        int[][] m1 = {{1, 2}, {3, 4}};
        int[][] m2 = {{5, 6}, {7, 8}};
        int[][] sum = new int[2][2];
        System.out.println("c) Matrix Addition:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum[i][j] = m1[i][j] + m2[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        // d) 3x3 Matrix Multiplication
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] b = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}; // Identity matrix
        int[][] prod = new int[3][3];
        System.out.println("d) 3x3 Matrix Multiplication:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    prod[i][j] += a[i][k] * b[k][j];
                }
                System.out.print(prod[i][j] + " ");
            }
            System.out.println();
        }
    }
}
