package lld.solid.srp;

/*
 * Single Responsibility Principle: a class should have only one reason to change.
 *
 * BAD (violates SRP): one class doing everything
 *
 *   class ShoppingCart {
 *       void addProduct(Product p)   { ... }  // cart logic
 *       double calculateTotal()      { ... }  // cart logic
 *       void printInvoice()          { ... }  // changes when the invoice format changes
 *       void saveToDatabase()        { ... }  // changes when the database changes
 *   }
 *
 * GOOD (follows SRP): each class has one job
 *
 *   Product              -> holds product data
 *   ShoppingCart         -> manages items and the total
 *   ShoppingCartPrinter  -> prints the invoice
 *   ShoppingCartStorage  -> saves the cart
 */
public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("Laptop", 55000));
        cart.addProduct(new Product("Mouse", 799.50));
        cart.addProduct(new Product("Keyboard", 1499));

        new ShoppingCartPrinter(cart).printInvoice();
        new ShoppingCartStorage(cart).saveToDatabase();
    }
}
