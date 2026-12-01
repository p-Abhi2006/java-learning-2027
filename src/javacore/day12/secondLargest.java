package javacore.day12;

import java.util.Scanner;

public class secondLargest {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int []arr=new int[5];
        System.out.println("Enter the array elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=s.nextInt();
        }
        int largest=Integer.MIN_VALUE;
        int sec_largest=Integer.MIN_VALUE;
        for(int num:arr){
            if(num>largest){
                sec_largest=largest;
                largest=num;
            }
            else  if(num>sec_largest && num<largest){
                sec_largest=num;
            }
        }if (sec_largest == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist");
        } else {
            System.out.println("Second Largest: " + sec_largest);
        }
    }
}
