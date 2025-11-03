/**
 * Java program to find numbers dividable by 3.
 */

package com.numbers;

/**
 * com.numbers.Main class.
 */

public class Main {

    // com.numbers.Main class to run java program
    public static void main(String[] args) {

        // Creating an array of 18 integers
        int arr [] = {12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29};

        // Checking if numbers are dividable by 3 and printing the result to console
        for (int index = 0; index < args.length; index++) {

            // Condition
            if (arr[index] % 3 == 0) {

                System.out.println(arr[index] + " is dividable by 3.");

            } else {

                System.out.println(arr[index] + " is dividable by 3.");

            }
        }
    }
}