package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Μετράει το πλήθος των θετικών ακεραίων
 * που δίνει ο χρήστης. Το πρόγραμμα σταματάει
 * όταν ο χρήστης δώσει αρνητικό ακέραιο. (sentinel)
 */
public class PositivesApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = 0;
        int positivesCount = 0;

//        System.out.println("Εισάγετε έναν ακέραιο (αρνητικό για τερματισμό): ");
//        num = in.nextInt();
//
//        while (num >= 0) {
//            positivesCount++;
//            System.out.println("Εισάγετε έναν ακέραιο (αρνητικό για τερματισμό): ");
//            num = in.nextInt();
//        }

        while (true) {
            System.out.println("Εισάγετε έναν ακέραιο (αρνητικό για τερματισμό): ");
            num = in.nextInt();
            if (num < 0) {
                break;
            }
            positivesCount++;
        }
        System.out.println("Το πλήθος των θετικών ακεραλιων είναι: " + positivesCount);
    }
}
