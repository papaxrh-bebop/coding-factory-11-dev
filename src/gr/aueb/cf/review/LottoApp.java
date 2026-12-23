package gr.aueb.cf.review;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Διαβάζει από τον χρήστη ένα αρχείο που περιέχει ακεραίους από 1 έως 49 και
 * δημιουργεί όλες τις εξάδες αριθμών γαι το παιχνίδι του ΛΟΤΤΟ.
 *
 * Κάθε εξάδα περνάει από τον έλεγχο μιας σειράς από φίλτρα που ελέγχει
 * αν η εξάδα συμμορφώνεται με κάποιους κανόνες που έχουν τεθεί από τον χρήστη.
 *
 * Όπως, να μην περιέχει τρεις ή περισσότερους ζυγούς αριθμούς ή,
 * τρεις ή περισσότερους μονούς ή,
 * να μην περιέχει τρεις ή περισσότερους συνεχόμενους αριθμούς ή,
 * τρεις ή περισσότερους ίδιους λήγοντες ή,
 * να μην περιέχει τρεις ή περισσότερους αριθμούς στην ίδια δεκάδα.
 */
public class LottoApp {

    public static void main(String[] args) {
        final int LOTTO_SIZE = 6;
        final int MAX_NUMBER = 49;
        int[] inputNumbers = new int[MAX_NUMBER];
        int pivot = 0;
        int[] result = new int[LOTTO_SIZE];
        int num = 0;
        int window;

        try (Scanner sc = new Scanner(new File("C:/tmp/lotto-in.txt"));
            PrintStream ps = new PrintStream(new File("C:/tmp/lotto-out.txt"))) {

            while ((num = sc.nextInt()) != -1 && (pivot <= MAX_NUMBER - 1)) {
                inputNumbers[pivot++] = num;
            }

            int[] numbers = Arrays.copyOfRange(inputNumbers, 0, pivot);
            Arrays.sort(numbers);

            window = pivot - LOTTO_SIZE;
            for (int i = 0; i <= window; i++) {
                for (int j = i + 1; j <= window + 1; j++) {
                    for (int k = j + 1; k <= window + 2; k++) {
                        for (int l = k + 1; l <= window + 3; l++) {
                            for (int m = l + 1; m <= window + 4; m++) {
                                for (int n = m + 1; n <= window + 5; n++) {
                                    result[0] = numbers[i];
                                    result[1] = numbers[j];
                                    result[2] = numbers[k];
                                    result[3] = numbers[l];
                                    result[4] = numbers[m];
                                    result[5] = numbers[n];

                                    // filters
                                    if (!isEvenCounter(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }

                                    if (!isOddCounter(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }

                                    if (!isSameDecade(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }

                                    if (!isConsecutive(result)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }

                                    if (!isSameLastDigit(result, 3)) {
                                        ps.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                        System.out.printf("%d %d %d %d %d %d\n", result[0], result[1], result[2],
                                                result[3], result[4], result[5]);
                                    }
                                }
                            }
                        }
                    }
                }
            }


        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static boolean isEvenCounter(int[] arr, int threshold) {
        int evenCounter = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                evenCounter++;
            }
        }

        return evenCounter >= threshold;
    }

    public static boolean isOddCounter(int[] arr, int threshold) {
        int oddCounter = 0;

        for (int num : arr) {
            if (num % 2 != 0) {
                oddCounter++;
            }
        }

        return oddCounter >= threshold;
    }

    public static boolean isSameDecade(int [] arr,int threshold) {
        int[] decades = new int[5];

        for (int num : arr) {
            decades[num / 10]++;
        }

        for (int count : decades) {
            if (count >= threshold) return true;
        }

        return false;
    }

    public static boolean isConsecutive(int [] arr) {
        for (int i = 0; i <= 3; i++) {
            if (arr[i] == arr[i + i] - 1 && arr[i] == arr[i + 2] - 2) {
                return true;
            }
        }

        return false;
    }

    public static boolean isSameLastDigit(int[] arr, int threshold) {
        int[] lastDigits = new int[10];

        for (int num : arr) {
            lastDigits[num % 10]++;
        }

        for (int count : lastDigits) {
            if (count >= threshold) return true;
        }

        return false;
    }
}
