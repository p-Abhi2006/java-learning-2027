package javacore.day14;

import java.util.Scanner;

public class Matrix_Multiplication {
    public static void main(String[] args) {
        int m, n,x,y;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows of matrix A:");
        m = sc.nextInt();
        System.out.println("Enter the number of columns of matrix A:");
        n = sc.nextInt();
        System.out.println("Enter the number of rows of matrix B:");
        x = sc.nextInt();
        System.out.println("Enter the number of columns of matrix B:");
        y = sc.nextInt();
        if(n!=x){
            System.out.println("Matrices are not compatible.Enter valid dimensions");
            return;
        }
        int[][] arr = new int[m][n];
        int[][] arr1 = new int[x][y];
        int[][] product = new int[m][y];
        System.out.println("Enter the matrix A elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the matrix B elements:");
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<m;i++) {
            for (int j = 0; j <y; j++) {
               product[i][j]=0;
               for(int k=0;k<n;k++){
                   product[i][j]= product[i][j]+arr[i][k]*arr1[k][j];
               }
            }
        }
        System.out.println("Product matrix elements:");
        for(int i=0;i<m;i++) {
            for (int j = 0; j < y; j++) {
                System.out.print(product[i][j]+" ");
            }System.out.println(" ");
    }
    }
}
