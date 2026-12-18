package gr.aueb.cf.ch2;

/**
 * Prints Integers.
 */
public class IntPrint {

    public static void main(String[] args) {
        int num = 10;

        System.out.println(num);
        System.out.printf("%d\n", num);

        System.out.println("Η τιμή του num είναι: " + num);
        System.out.printf("Η τιμή του num είναι: %d\n", num);
    }
}
