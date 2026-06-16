// ======================================================
// Exercise 3 – String Stats
// ======================================================

import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // Ask user for sentence
        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();

        // Counters
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        // Loop through every character
        for (char ch : text.toCharArray()) {

            // Convert character to lowercase
            char c = Character.toLowerCase(ch);

            // Check vowels
            if ("aeiou".indexOf(c) != -1) {

                vowels++;

            }

            // Check consonants
            else if (Character.isLetter(c)) {

                consonants++;

            }

            // Check digits
            else if (Character.isDigit(c)) {

                digits++;

            }

            // Check spaces
            else if (Character.isSpaceChar(c)) {

                spaces++;
            }
        }

        // Print results
        System.out.println("Vowels    : " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits    : " + digits);
        System.out.println("Spaces    : " + spaces);
    }
}