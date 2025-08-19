package ASSESSMENT1;
//Write a program that reads a set of integers, and then prints the sum of the
//even and odd integers.
import java.util.Scanner;

public class EvenAndOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int evenSum = 0;
        int oddSum = 0;

        System.out.println("How many numbers do you want to enter? ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenSum += num;
            } else {
                oddSum += num;
            }
        }

        System.out.println("Sum of even numbers = " + evenSum);
        System.out.println("Sum of odd numbers = " + oddSum);

        sc.close();


    }
}
