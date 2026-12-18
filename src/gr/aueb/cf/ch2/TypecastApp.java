package gr.aueb.cf.ch2;

/**
 * Typecast Demo.
 */
public class TypecastApp {

    public static void main(String[] args) {
        int myInt = 10; // 32-bit
        long myLong = 20L; // type suffix

        myInt = (int)myLong; // error-prone
        myLong = myInt; // Automated Typecast
    }
}
