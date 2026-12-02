package javacore.day14;

import java.util.Scanner;

public class Matrix_Addition {
    public static void main(String[] args) {
        int m, n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        m = sc.nextInt();
        System.out.println("Enter the number of columns:");
        n = sc.nextInt();
        int[][] arr = new int[m][n];
        int[][] arr1 = new int[m][n];

        System.out.println("Enter the matrix A elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the matrix B elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Sum matrix elements:");
        for(int i=0;i<m;i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr1[i][j] + arr[i][j]+" ");
            }System.out.println(" ");
        }

    }
}
