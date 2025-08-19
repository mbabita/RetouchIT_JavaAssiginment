package ASSESSMENT1;

import java.util.Scanner;

//Question1 :In a program,input 3 numbers:A,B and C.You have to output the average of
//these 3 numbers.


public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number A : ");
        int A = sc.nextInt();
        System.out.println("Enter second number B : ");
        int B = sc.nextInt();
        System.out.println("Enter third number C : ");
        int C = sc.nextInt();

        double average = (A + B + C) / 3.0 ;

        System.out.println("The Average is : " + average);
        sc.close();


    }
}
