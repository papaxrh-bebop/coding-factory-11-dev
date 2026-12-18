package gr.aueb.cf.ch7;

/**
 * Επιστρέφει την πρώτη θέση εμφάνισης ενός χαρακτήρα
 * ή ενός sub-string μέσα σε ένα άλλο string.
 */
public class StrIndexOf {

    public static void main(String[] args) {
        String s = "Coding Factory";


        int positionOding = s.indexOf("x");
        System.out.println("The index of 'oding' is: " + positionOding);

        int positionOfLastO = s.lastIndexOf("o");
        System.out.println("The last index of 'o' is: " + positionOfLastO);

        String fileName = "hello.txt";
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1);
        System.out.println("The extension is: " + extension);
        String fileNameWithoutExtension = fileName.substring(0, fileName.lastIndexOf("."));
        System.out.println("The filename without the extension is: " + fileNameWithoutExtension);

        //charAt
        char ch = s.charAt(0);
        System.out.println("The first character is: " + ch);
    }

}
