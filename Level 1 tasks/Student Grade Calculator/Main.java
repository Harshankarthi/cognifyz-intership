import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask for number of grades
        System.out.print("Enter the number of grades: ");
        int n = sc.nextInt();

        // Create array to store grades
        double[] grades = new double[n];
        double sum = 0;

        // Input grades using loop
        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextDouble();
            sum += grades[i];
        }

        // Calculate average
        double average = sum / n;

        // Display result
        System.out.println("Average Grade: " + average);

        sc.close();
    }
}
