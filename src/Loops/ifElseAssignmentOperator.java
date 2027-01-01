/*Write a Java program in package Loops with a class named EmailCheck.

Declare boolean hasAtSign = true; and boolean emailOk;.
Use an if-else with an assignment in the condition, if (emailOk = hasAtSign), to print "Email accepted" when the condition is true and "Email rejected" when it is false.
Run the program. Then change hasAtSign to false, and run it again.*/

package Loops;

public class ifElseAssignmentOperator {
    public static void main (String args []) {
        boolean hasAtSign = true;
        boolean emailOk;

        if (emailOk = hasAtSign) {
            System.out.println ("Email Accepted");
        }
        else {
            System.out.println ("Email Rejected");
        }
    }
}
