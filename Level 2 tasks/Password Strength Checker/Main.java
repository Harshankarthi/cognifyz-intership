import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        checkPasswordStrength(password);
    }

    static void checkPasswordStrength(String password) {
        int score = 0;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Check length
        if (password.length() >= 8) {
            score++;
        }

        // Check each character
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        // Display results
        System.out.println("\nPassword Analysis:");
        System.out.println("Length >= 8      : " + hasUpper);
        System.out.println("Uppercase Letter: " + hasUpper);
        System.out.println("Lowercase Letter: " + hasLower);
        System.out.println("Number          : " + hasDigit);
        System.out.println("Special Char    : " + hasSpecial);

        // Strength result
        if (score <= 2) {
            System.out.println("\nPassword Strength: WEAK");
        } else if (score <= 4) {
            System.out.println("\nPassword Strength: MEDIUM");
        } else {
            System.out.println("\nPassword Strength: STRONG");
        }
    }
}
