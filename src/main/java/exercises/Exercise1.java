
// Exercise 1 – Word Reverse
import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a word
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        // Reverse the word using StringBuilder
        String reversed = new StringBuilder(word).reverse().toString();

        // Print reversed word
        System.out.println("Reversed: " + reversed);
    }
}
