package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ
 * και το πρόγραμμα το μετατρέπει σε δολλάρια ΗΠΑ
 * με βάση μία ισοτιμία. Έστω 1 ευρώ = 99 cents.
 *
 * Για παράδειγμα, αν ο χρήστης δώσει 100 ευρώ, τότε
 * τα συνολικά USA cents είναι 9900 και αυτό αντιστοιχεί
 * σε 99 USA dollars και 0 USA cents.
 */
public class EurosToUsdConverter {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίση μεταβλητών
        final int PARITY = 99;
        final int CENTS_PER_DOLLAR = 100;

        Scanner sc = new Scanner(System.in);
        int inputEuros = 0;
        int totalUsaCents = 0;
        int UsaDollars = 0;
        int UsaCents = 0;

        //Data Input
        System.out.println("Εισάγετε ποσό σε ευρώ");
        inputEuros = sc.nextInt();

        //Data Process
        totalUsaCents = inputEuros * PARITY;
        UsaDollars = totalUsaCents / CENTS_PER_DOLLAR;
        UsaCents = totalUsaCents % CENTS_PER_DOLLAR;

        //Data Output
        System.out.printf("%d ευρώ = %d USA dollars και %d USA cents", inputEuros, UsaDollars, UsaCents);
    }
}
