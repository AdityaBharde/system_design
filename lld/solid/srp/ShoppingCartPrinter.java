package lld.solid.srp;

// Responsibility: print the invoice.
// Changing the invoice format only touches this class.
public class ShoppingCartPrinter {
    private final ShoppingCart cart;

    public ShoppingCartPrinter(ShoppingCart cart) {
        this.cart = cart;
    }

    public void printInvoice() {
        System.out.println("----- Invoice -----");
        for (Product p : cart.getProducts()) {
            System.out.printf("%-12s Rs %8.2f%n", p.getName(), p.getPrice());
        }
        System.out.printf("%-12s Rs %8.2f%n", "Total", cart.calculateTotal());
    }
}
