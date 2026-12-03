
package javacore.day15;

import java.util.Arrays;

public class Arrays_Utility_Advanced {

    public static void main(String[] args) {

        // 1. Arrays.deepToString()
        int[][] arr1 = {
                {10, 20, 30},
                {40, 50, 60}
        };

        System.out.println("1. deepToString():");
        System.out.println(Arrays.deepToString(arr1));


        // 2. Arrays.deepEquals()
        int[][] arr2 = {
                {10, 20, 30},
                {40, 50, 60}
        };

        System.out.println("\n2. deepEquals():");
        System.out.println(Arrays.deepEquals(arr1, arr2));


        // 3. Arrays.copyOfRange()
        int[] numbers = {10, 20, 30, 40, 50, 60};

        int[] copiedArray = Arrays.copyOfRange(numbers, 1, 4);

        System.out.println("\n3. copyOfRange():");
        System.out.println(Arrays.toString(copiedArray));


        // 4. Arrays.stream()
        int[] values = {10, 20, 30, 40, 50};

        System.out.println("\n4. stream():");

        System.out.println("Sum: " + Arrays.stream(values).sum());
        System.out.println("Minimum: " + Arrays.stream(values).min().getAsInt());
        System.out.println("Maximum: " + Arrays.stream(values).max().getAsInt());
        System.out.println("Count: " + Arrays.stream(values).count());
        System.out.println("Average: " + Arrays.stream(values).average().getAsDouble());
        int result = Arrays.stream(values)
                .filter(num -> num % 2 == 0)
                .sum();
        System.out.println("Even_numbers_count:"+result);
    }
}
