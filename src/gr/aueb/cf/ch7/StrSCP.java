package gr.aueb.cf.ch7;

/**
 * SCP (String Constant Pull) is a special area in the
 * heap where string literals are stored. SCP works due to the
 * immutability of strings
 */
public class StrSCP {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";

        s2 = "coding Plus";     //no side effect for s1, because strings are immutable
    }
}
