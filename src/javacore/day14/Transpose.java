package javacore.day14;

import java.util.Scanner;

public class Transpose {
    public static void main(String[] args) {
        int m,n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        m= sc.nextInt();
        System.out.println("Enter the number of columns:");
        n= sc.nextInt();
        int [][]arr=new int[m][n];
        System.out.println("Enter the matrix elements:");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }}
        System.out.println("Matrix:");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");

            }  System.out.print("\n");}
        System.out.println("Matrix transpose:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[j][i]+" ");

            }  System.out.print("\n");}
    }
}
