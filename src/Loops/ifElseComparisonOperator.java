/*Declare int statusCode = 401; and int loginAttempts = 5; and int lockoutLimit = 5;. Use if-else to print:

        "PASS" if statusCode equals 200
        "LOCKED" if statusCode equals 401 and loginAttempts equals lockoutLimit
"RETRY" if statusCode equals 401 and loginAttempts is less than lockoutLimit
"ERROR: unexpected status" for anything else*/

package Loops;

public class ifElseComparisonOperator {
    public static void main (String args[]) {

        int statusCode = 401;
        int logInAttempts = 5;
        int lockOutLimits = 5;

        if (statusCode == 200) {
            System.out.println ("PASS");
        }
        else if (statusCode == 401 && logInAttempts == lockOutLimits) {
                System.out.println ("LOCKED");
        }
        else if (statusCode == 401 && logInAttempts < lockOutLimits) {
            System.out.println ("RETRY");
        }
        else {
            System.out.println ("ERROR: unexpected status");
        }
    }
}
