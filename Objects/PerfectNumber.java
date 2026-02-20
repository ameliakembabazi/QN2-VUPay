package Objects;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PerfectNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number = 0;

        // (i) Prompt user and validate input using exception handling
        try {
            System.out.print("Enter a positive integer: ");
            number = scanner.nextInt();

            if (number <= 0) {
                throw new IllegalArgumentException("Number must be greater than zero.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a whole number.");
            return;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        // (ii) Calculate sum of proper divisors
        int divisorSum = 0;

        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                divisorSum += i;
            }
        }

        // (iii) Determine and display result
        if (divisorSum == number) {
            System.out.println(number + " is a perfect number.");
        } else {
            System.out.println(number + " is not a perfect number.");
        }

        scanner.close();
    }
}