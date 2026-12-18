package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης προσπαθεί επαναληπτικά
 * να μαντέψει το μυστικό ακέραιο.
 */
public class SecretIterative {

    public static void main(String[] args) {
        final int SECRET = 12;

        Scanner sc = new Scanner(System.in);
        int guess = 0;

        while (true) {
            System.out.println("Guess a number (int):");
            guess = sc.nextInt();

            if (guess != SECRET) {
                System.out.println("Wrong guess. Try again.");
                continue;
            }
            System.out.println("Congratulations! You guessed correctly!");
            break;

//            if (guess == SECRET) {
//                System.out.println("Congratulatios! You guessed correctly!");
//                break;
//            } else {
//                System.out.println("Wrong guess. Try again.");
//            }


        }
    }
}
