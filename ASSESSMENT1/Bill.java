package ASSESSMENT1;

import java.util.Scanner;

     // :Enter cost of 3 items from the user(using float datatype) -a pencil,a pen and an eraser.

public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the cost of pencil : ");
        float pencil = sc.nextFloat();
        System.out.println("Enter the cost of pen : ");
        float pen = sc.nextFloat();
        System.out.println("Enter the cost of eraser : ");
        float eraser = sc.nextFloat();

        float total = pencil + pen + eraser ;

        float gst = total * 0.18f;
        float finalBill = total + gst;

        //System.out.println(" Total Bill Without GST : " + total);
        System.out.println("GST (18%): " + gst);
        System.out.println("Final Bill with GST: " + finalBill);

        sc.close();

    }
}
