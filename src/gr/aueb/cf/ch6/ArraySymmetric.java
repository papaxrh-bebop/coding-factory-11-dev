package gr.aueb.cf.ch6;

/**
 * Ένας πίνακας είναι συμμετρικός αν διαβάζεται το ίδιο
 * από αριστερά προς τα δεξιά και από δεξιά προς τα αριστερά.
 * Για παράδειγμα, ο πίνακας {1, 2, 3, 2, 1} είναι συμμετρικός.
 * Και ο πίνακας {1, 2, 3, 3, 2, 1} είναι συμμετρικός.
 */
public class ArraySymmetric {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 2, 1};
        int[] arr2 = {1, 2, 3, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};

        System.out.println(isArraySymmetric(arr1));
        System.out.println(isArraySymmetric(arr2));
        System.out.println(isArraySymmetric(arr3));
    }

    // Μέθοδος που ελέγχει αν ένας πίνακας είναι συμμετρικός.
    public static boolean isArraySymmetric(int[] arr) {
        if (arr == null) return false;

        int i;
        int j;
        for (i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }

        }
        return true;
    }
}
