package javacore.day13;

import java.util.Scanner;

public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int m = sc.nextInt();
        System.out.println("Enter number of columns:");
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        System.out.println("Enter element:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("2D array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
//Row_sum
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = 0; j < arr[i].length; j++) {
                sum+=arr[i][j];
            }
            System.out.println(sum);
        }
        System.out.println();
//Column_sum
        for (int i = 0; i < arr[0].length; i++) {
            int sum1=0;
            for (int j = 0; j <arr.length; j++) {
                sum1+=arr[j][i];
            }System.out.println(sum1);
        }System.out.println();
        sc.close();
    }
}

