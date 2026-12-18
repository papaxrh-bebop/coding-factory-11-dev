package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Τριαδικός τελεστής για τον υπολογισμό
 * του μικρότερου μεταξύ δύο ακεραίων.
 */
public class TernaryApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;

        System.out.println("Εισάγετε δύο ακεραίους");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

//        //Conditional Assignment
//        if (num1 < num2) {
//            min = num1;
//        } else {
//            min = num2;
//        }

        min = (num1 < num2) ? num1 : num2;  //Τριαδικός Τελεστής

        System.out.printf("Ο μικρότερος ακέραιος μεταξύ των %d και %d είναι %d\n", num1, num2, min);
    }

}
