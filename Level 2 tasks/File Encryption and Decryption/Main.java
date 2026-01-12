import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.print("Choose option (1 or 2): ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter input file path: ");
        String inputFile = sc.nextLine();

        System.out.print("Enter output file path: ");
        String outputFile = sc.nextLine();

        System.out.print("Enter key (number): ");
        int key = sc.nextInt();

        try {
            if (choice == 1) {
                processFile(inputFile, outputFile, key);
                System.out.println("File encrypted successfully!");
            } else if (choice == 2) {
                processFile(inputFile, outputFile, -key);
                System.out.println("File decrypted successfully!");
            } else {
                System.out.println("Invalid choice!");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void processFile(String inputFile, String outputFile, int key) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

        String line;
        while ((line = reader.readLine()) != null) {
            String processedLine = encryptDecrypt(line, key);
            writer.write(processedLine);
            writer.newLine();
        }

        reader.close();
        writer.close();
    }

    static String encryptDecrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            ch += key;
            result.append(ch);
        }
        return result.toString();
    }
}
