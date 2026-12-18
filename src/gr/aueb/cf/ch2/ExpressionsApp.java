package gr.aueb.cf.ch2;

/**
 * Expressions Demo
 */
public class ExpressionsApp {

    public static void main(String[] args) {
        int wallet = 50;
        int productCost = 10;
        int productsCount = 5;
        int totalCost = 0;

        totalCost = productCost * productsCount;
        wallet -= totalCost; //-=: wallet = wallet - totalCost

        productsCount++;
        productCost--;
        wallet += 100;

        System.out.printf("Product Count = %d, Product Cost = %d\n", productsCount, productCost);
        System.out.printf("Wallet: %d", wallet);
    }
}
