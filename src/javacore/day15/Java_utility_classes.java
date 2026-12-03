package javacore.day15;

import java.util.Arrays;
import java.util.Scanner;

public class Java_utility_classes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array A:");
        int n = sc.nextInt();
        int[]A = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
               A[i]= sc.nextInt();
            }
        System.out.println("Enter size of the array B:");
        int m = sc.nextInt();
        int[]B = new int[m];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < m; i++) {
            B[i]= sc.nextInt();
        }
        System.out.println("Enter the key element to search:");
        int key=sc.nextInt();
        System.out.println("Original array:");
        System.out.println(Arrays.toString(A));
        Arrays.sort(A);
        System.out.println("Sorted array in ascending order:");
        System.out.println(Arrays.toString(A));
       int result=Arrays.binarySearch(A,key);
if(result<0){
    System.out.println("Element not found");
}
else{
    System.out.println("Element found at "+result);
}
boolean flag=false;
if(Arrays.equals(A,B)){
    flag=true;
}
if(flag==true){
    System.out.println("The elements of array A and B are equal and are in correct order");
}
else{
    System.out.println("The elements of array A and B are not equal or are not in correct order");
}
sc.close();
    }
}
