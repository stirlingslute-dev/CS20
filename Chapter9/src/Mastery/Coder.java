/*
 Program: MySavings.java          Last Date of this Revision: September 30, 2019

Purpose: Create a Coder application that prompts the user for a string and then displays an encoded string.
The encoding should add 2 to the Unicode value of each letter to create a new letter. The application
should keep all spaces between the words in their original places and the letters x and y should
be converted to a and b, respectively

Author: Your Name, Stirling
School: CHHS
Course: Computer Science 20 
 */
package Mastery;

import java.util.Scanner;

public class Coder {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        // Ask the user to enter a string
        System.out.print("Enter a string to encode: ");
        String message = input.nextLine();

        // Create an empty string for the encoded message
        String encodedMessage = "";

        // Go through each character in the message
        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            // Keep spaces in their original positions
            if (letter == ' ') {
                encodedMessage = encodedMessage + ' ';
            }
            // Change x to a
            else if (letter == 'x') {
                encodedMessage = encodedMessage + 'a';
            }
            // Change y to b
            else if (letter == 'y') {
                encodedMessage = encodedMessage + 'b';
            }
            // Add 2 to the Unicode value of other letters
            else {
                letter = (char)(letter + 2);
                encodedMessage = encodedMessage + letter;
            }
        }

        // Display the encoded message
        System.out.println("Encoded string: " + encodedMessage);

        input.close();
  }
}
/*Screen dump
 Enter a string to encode: computer
Encoded string: eqorwvgt

Enter a string to encode: science
Encoded string: uekgpeg

Enter a string to encode: stirling
Encoded string: uvktnkpi
 */

