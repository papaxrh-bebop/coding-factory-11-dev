package gr.aueb.cf.ch3;

/**
 * Εμφανίζει 10 οριζόντια αστεράκια,
 * δηλαδή 1 αστεράκι 10 φορες.
 */
public class Stars10 {

    public static void main(String[] args) {

        int i = 1;          //start index 1
        while (i <= 10) {   //end index 10
            System.out.print("*");
            i++;            // step
        }
    }
}
