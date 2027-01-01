package Loops;

import java.util.Scanner;

public class bankAccountEligibility {
    public static void main (String args []) {

        System.out.print ("Kindly mention your age : ");

        Scanner input = new Scanner (System.in);

        int age = input.nextInt();

        if (age >= 21) {
            System.out.println("Eligible");
        }
        else {
            System.out.println("Ineligible");
        }

        input.close();
    }
}
