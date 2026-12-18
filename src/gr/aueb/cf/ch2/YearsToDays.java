package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την ηλικία του σε έτη
 * και το πρόγραμμα την επιστρέφει σε μέρες.
 * Θεωρούμε ότι ένα έτος είναι 365 ημέρες.
 */
public class YearsToDays {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση μεταβλητών
        Scanner sc = new Scanner(System.in);
        int inputAgeInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        //Data Input
        System.out.println("Εισάγετε την ηλικία σας σε έτη");
        inputAgeInYears = sc.nextInt();

        //Process
        ageInDays = inputAgeInYears * DAYS_IN_YEAR;

        //Output
        System.out.printf("Ηλικία σε έτη=%d, Ηλικία σε ημέρες=%d\n", inputAgeInYears, ageInDays);
    }
}
