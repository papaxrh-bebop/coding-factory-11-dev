package gr.aueb.cf.ch7;

/**
 * Διάφορες λειτουργίες με Strings.
 */
public class StrEtc {

    public static void main(String[] args) {

        //Split a string into an array of strings
        String s = "Athens University Of Economics And Business";
        String[] lexemes;

        lexemes = s.split(" ");

        for (String lexeme : lexemes) {
            System.out.println(lexeme);
        }

        //Concatenate strings
        String s1 = "Coding";
        String s2 = "Factory";
        String s3 = s1 + s2;
        String s4 = s1.concat(s2);

        //Replace
        String s5 = s.replace(" ", "_");
        String s6 = s.replaceAll(" +", "_");

        //Format
        char row = 'A';
        int column = 12;
        String seat = String.format("%c%d", row, column);

        //Trim
        String s7 = "    Coding Factory    ";
        String s8 = s7.trim();

        //To Lower/Upper case
        String s9 = "Coding Factory";
        String s10 = "coding factory";

        //Normalize
        boolean areEqualIgnoringCase = s9.toUpperCase().equals(s10.toUpperCase());  //equalsIgnoreCase
    }
}
