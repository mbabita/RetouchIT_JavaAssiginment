package ASSESSMENT1;

import java.util.Scanner;
        // 1. Write a  Java Program To Get A Number From The User And Print Whether It
        //Is positive or negative.

public class PositiveOrNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number : ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("The number is Positive.");
        } else if (num < 0){
            System.out.println("The number is Negative.");
        } else {
            System.out.println("The number is Zero");
            sc.close();
        }
    }
}