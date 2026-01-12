import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Character sets
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()-_=+<>?/";

        String characters = "";

        // User input
        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include lowercase letters? (yes/no): ");
        String lowerChoice = sc.next();

        System.out.print("Include uppercase letters? (yes/no): ");
        String upperChoice = sc.next();

        System.out.print("Include numbers? (yes/no): ");
        String numberChoice = sc.next();

        System.out.print("Include special characters? (yes/no): ");
        String specialChoice = sc.next();

        // Build character pool
        if (lowerChoice.equalsIgnoreCase("yes")) {
            characters += lowercase;
        }
        if (upperChoice.equalsIgnoreCase("yes")) {
            characters += uppercase;
        }
        if (numberChoice.equalsIgnoreCase("yes")) {
            characters += numbers;
        }
        if (specialChoice.equalsIgnoreCase("yes")) {
            characters += special;
        }

        // Validation
        if (characters.isEmpty()) {
            System.out.println("Error: Please select at least one character type.");
            sc.close();
            return;
        }

        // Generate password
        String password = "";
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password += characters.charAt(index);
        }

        // Output
        System.out.println("Generated Password: " + password);

        sc.close();
    }
}
