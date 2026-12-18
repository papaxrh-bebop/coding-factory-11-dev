package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο, έστω n
 * και το πρόγραμμα υπολογίζει το άθροισμα
 * 1 + 2 + ... + n.
 */
public class SumApp2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int sum = 0;
        int i = 1;

        System.out.println("Εισάγετε έναν ακέραιο για να υπολογίσετε το άθροισμα");
        num = sc.nextInt();

        while (i <= num) {
            sum += i;
            i++;
        }

        System.out.println("Το άθροισμα είναι: " + sum);
    }
}
