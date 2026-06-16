import java.util.Scanner;

public class Exercise2 {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // Ask user for email
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        // Find position of @
        int atIndex = email.indexOf("@");

        // Extract username
        String username = email.substring(0, atIndex);

        // Extract domain
        String domain = email.substring(atIndex + 1);

        // Print results
        System.out.println("Username: " + username);
        System.out.println("Domain  : " + domain);
    }
}
