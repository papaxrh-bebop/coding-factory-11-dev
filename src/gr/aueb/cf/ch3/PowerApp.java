package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει τη βάση και τη δύναμη (base και power).
 * Το πρόγραμμα υπολογίζει το base^power και το εκτυπώνει.
 */
public class PowerApp {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        System.out.println("Εισάγετε τη βάση και τη δύναμη (base & power)");
        base = in.nextInt();
        power = in.nextInt();

        while (i <= power) {
            result *= base;     //result = result * base
            i++;
        }

        System.out.printf("%d^%d = %d\n", base, power, result);
    }
}
