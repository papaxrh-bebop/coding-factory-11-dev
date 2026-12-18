package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει δύο ακεραίους από το stdin δηλαδή
 * keyboard
 * αι υπολογίζει το άθροισμα και το εκτυπώνει.
 */
public class AddScannerApp {
    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταβλητών
        Scanner sc = new Scanner(System.in); //stdin
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        //Input
        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        //Process
        sum = num1 + num2;

        //Output
        System.out.printf("Το άθροισμα των %d και %d είναι %d\n", num1, num2, sum);
    }
}
