package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο n και το
 * πρόγραμμα επιστρέφει το γινόμενο
 * 1 * 2 * ... * n.
 */
public class MulApp {

    public static void main(String[] args) {

        //Δήλωση και αρχικοποίση μεταβλητώμ
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int product = 1;
        int i = 1;

        //Data Input
        System.out.println("Εισάγετε έναν ακέραιο:");
        num = sc.nextInt();

        //Process
        while (i <= num) {
            product = product * i;  // product *= i
            i++;

        }

        //Data Output
        System.out.println("Το αποτέλεσμα είναι: " + product);
    }
}
