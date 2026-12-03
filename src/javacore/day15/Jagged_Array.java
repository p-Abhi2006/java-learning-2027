package javacore.day15;

import java.util.Scanner;

public class Jagged_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int m = sc.nextInt();int n;
        int[][] arr = new int[m][];
        for (int i = 0; i < m; i++) {
            System.out.println("Enter the number of elements in row " + (i) + ":");
            n=sc.nextInt();
            arr[i]=new int[n];
        }
        System.out.println("Enter the matrix elements:");
        for(int i=0;i<arr.length;i++){
    for(int j=0;j<arr[i].length;j++){
        arr[i][j]=sc.nextInt();
    }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
               System.out.print(arr[i][j]+" ");
            }System.out.println("");
        }
        for(int i=0;i<arr.length;i++) {
            int result=0;
            for (int j = 0; j < arr[i].length; j++) {
                result+=arr[i][j];
            }
            System.out.print("Row "+i+" sum:"+result);
            System.out.println("");
        }
    }
}