package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο. Το πρόγραμμα
 * υπολογίζει την απόλυτη τιμή του ακεραίου. Η
 * απόλυτη τιμή είναι πάντα θετικός αριθμός.
 */
public class AbsApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("Εισάγετε έναν ακέραιο:");
        num = sc.nextInt();

        abs = num >= 0 ? num : -num;

        System.out.println("Η απόλυτη τιμή του " + num + " είναι: " + abs);
    }
}
