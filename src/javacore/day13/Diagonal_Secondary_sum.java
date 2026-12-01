
package javacore.day13;

import java.util.Scanner;

public class Diagonal_Secondary_sum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of square matrix:");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Display matrix
        System.out.println("Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Main diagonal sum
        int mainSum = 0;

        for (int i = 0; i < n; i++) {
            mainSum += arr[i][i];
        }

        // Secondary diagonal sum
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            secondarySum += arr[i][n - 1 - i];
        }
        System.out.println("Main diagonal sum = " + mainSum);
        System.out.println("Secondary diagonal sum = " + secondarySum);

        sc.close();
    }
}
