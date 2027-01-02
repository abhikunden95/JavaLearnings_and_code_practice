package Loops;

import java.util.Scanner;

public class dayNameFromNumber {
    public static void main (String args []) {
        System.out.print ("Please mention a positive integer number : ");

        Scanner input = new Scanner (System.in);

        int number = input.nextInt();

        if (number <= 0 || number > 7) {
            System.out.println ("Number should be positive integer between 1-7");
            return;
        }

        if (number == 1) {
            System.out.println("Sunday");
        }
        else if (number == 2) {
            System.out.println("Monday");
        }
        else if (number == 3) {
            System.out.println("Tuesday");
        }
        else if (number == 4) {
            System.out.println("Wednesday");
        }
        else if (number == 5) {
            System.out.println("Thursday");
        }
        else if (number == 6) {
            System.out.println("Friday");
        }
        else {
            System.out.println("Saturday");
        }
    }
}
