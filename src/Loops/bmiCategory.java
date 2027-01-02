package Loops;

import java.util.Scanner;

public class bmiCategory {
    public static void main (String args []) {

        System.out.println ("Welcome to BMI check!");

        System.out.print ("Enter your weight in kg : ");

        Scanner input = new Scanner (System.in);

        Double weight = input.nextDouble();

        System.out.print ("Enter your height in meters : ");

        Double height = input.nextDouble();

        if (height <= 0) {
            System.out.println("Invalid height");
            return;
        }

        Double computeBMI = (weight/(height * height));

        if (computeBMI < 18.5) {
            System.out.println("Underweight - " + String.format("%.2f", computeBMI));
        }
        else if (computeBMI > 18.5 && computeBMI < 25) {
            System.out.println("Normal - " + String.format("%.2f", computeBMI));
        }
        else if (computeBMI > 25 && computeBMI < 30) {
            System.out.println("Overweight - " + String.format("%.2f", computeBMI));
        }
        else {
            System.out.println("Obese - " +  String.format("%.2f", computeBMI));
        }

        input.close();
    }
}
