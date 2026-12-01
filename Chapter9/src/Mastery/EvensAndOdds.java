/*
 Program: LunchOrder.java          Last Date of this Revision: September 30, 2019

Purpose: Create an EvensAndOdds application that generates 25 random integers between 0 and 99 and then
displays all the evens on one line and all the odds on the next line.

Author: Your Name, Stirling
School: CHHS
Course: Computer Science 20 
 */
package Mastery;

import java.util.Random;

public class EvensAndOdds {

	public static void main(String[] args) {
		
		Random random = new Random();

        // Create an array to have 25 random integers
        int[] numbers = new int[25];

        // Make 25 random numbers between 0 and 99
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100);
        }

        // Display all even numbers on one line
        System.out.print("Evens: ");

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
            }
        }

        // Display all odd numbers on the next line
        System.out.println();
        System.out.print("Odds: ");

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                System.out.print(numbers[i] + " ");
            }
        }

    }
}
/*Screen dump
 Evens: 90 60 4 22 36 22 54 24 64 4 32 96 22 62 8 
Odds: 31 85 83 37 73 5 19 13 67 99 

Evens: 62 98 46 16 58 98 10 84 28 54 
Odds: 89 85 71 85 57 35 85 81 91 45 87 69 61 41 97

Evens: 94 90 56 4 48 2 56 34 74 12 92 
Odds: 43 47 29 27 33 33 17 29 77 43 39 33 69 3 
 */

