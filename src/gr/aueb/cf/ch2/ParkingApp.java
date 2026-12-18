package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Σε ένα χώρο στάθμευσης η 1η ώρα κοστίζει 2 ευρώ (200 λεπτά)
 * και η κάθε επόμενη ώρα κοστίζει 1.5 ευρώ (150 λεπτά).
 *
 * Ο χρήστης εισάγει τον αριθμό των ωρών που στάθμευσε και το
 * πρόγραμμα επιστρέφει το συνολικό κόστος.
 *
 * Αν για παράδειγμα ο χρήστης στάθμευσε 6 ώρες τότε το
 * συνολικό κόστος είναι 9 ώρες και 50 λεπτά.
 */
public class ParkingApp {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίση μεταβλητών
        Scanner in = new Scanner(System.in);
        int inputHours = 0;
        int euros = 0;
        int cents = 0;
        int totalCostInCents = 0;
        final int FIRST_HOUR_COST = 200;
        final int EACH_ADDITIONAL_HOUR_COST = 150;
        final int CENTS_PER_EURO = 100;

        //Data Input
        System.out.println("Εισάγετε ώρες στάθμευσης");
        inputHours = in.nextInt();

        //Process
        totalCostInCents = FIRST_HOUR_COST + (inputHours - 1) * EACH_ADDITIONAL_HOUR_COST;
        euros = totalCostInCents / CENTS_PER_EURO;
        cents = totalCostInCents % CENTS_PER_EURO;

        //Output
        System.out.printf("Συνολικό κόστος στάθμευσης είναι %d ευρώ και %d λεπτά\n", euros, cents);
    }
}
