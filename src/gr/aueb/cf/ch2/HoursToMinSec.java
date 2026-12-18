package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο που αντιστοιχεί σε ώρες (hours)
 * και το πρόγραμμα το επιστρέφει σε λεπτά (minutes)
 * και δευτερόλεπτα (seconds) και τα εκτυπώνει.
 */
public class HoursToMinSec {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίηση
        Scanner in = new Scanner(System.in);

        int inputHours = 0;
        int minutes = 0;
        int seconds = 0;
        final int MINUTES_PER_HOUR = 60;
        final int SECONDS_PER_SECONDS = 60 * 60;

        //Input
        System.out.println("Εισάγετε των αριθμών των ωρών");
        inputHours = in.nextInt();

        //Process
        minutes = inputHours * MINUTES_PER_HOUR;
        seconds = inputHours * SECONDS_PER_SECONDS;

        //Output
        System.out.printf("Ώρες=%d, Λεπτά=%d, Δευτερόλεπτα=%d\n", inputHours, minutes, seconds);
    }
}
