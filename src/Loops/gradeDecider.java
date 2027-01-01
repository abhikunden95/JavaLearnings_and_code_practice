package Loops;

import java.util.Scanner;

public class gradeDecider {
    public static void main (String args []) {

        System.out.print ("Please mention your grades : ");

        Scanner input = new Scanner(System.in);

        int grades = input.nextInt();

        if (grades >= 60) {
            System.out.println ("Pass");
        }
        else {
            System.out.println ("Fail");
        }

        input.close();
    }
}
