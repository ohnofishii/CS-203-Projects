/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/
package Project2.Backend;

import java.util.Random; // for generating random numbers

public class DataGenerator {

    // Desc: Generate random set of numbers to sort based on the user's requested input size
    // Input: An integer to determine amount of numbers to generate for size
    // Output: An array of random numbers based on input size
    public static int[] generateRandom(int size) {
        int[] arr = new int[size]; // Create the array based on input size
        Random rand = new Random(); // Calling random function to generate random numbers
        int maxVal = Math.max(100, size * 10); 

        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(maxVal); // assign the random number to an array position
        }
        return arr; // outputing the array
    }

    // Desc: Generate a set of numbers from smallest to largest to sort based on the user's requested input size
    // Input: An integer to determine amount of numbers to generate for size
    // Output: An array of ascending numbers based on input size
    public static int[] generateAscending(int size) {
        int[] arr = new int[size]; // Create the array based on input size
        for (int i = 0; i < size; i++) { 
            arr[i] = i; // assign the number to an array position
        }
        return arr; // outputting the array
    }

    // Desc: Generate a set of numbers from largest to smallest to sort based on the user's requested input size
    // Input: An integer to determine amount of numbers to generate for size
    // Output: An array of descending numbers based on input size
    public static int[] generateDescending(int size) {
        int[] arr = new int[size]; // Create the array based on input size
        for (int i = 0; i < size; i++) {
            arr[i] = size - 1 - i; // assign the number to an array positon
        }
        return arr; // outputting the array
    }
}