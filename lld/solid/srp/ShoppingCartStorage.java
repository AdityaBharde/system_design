package lld.solid.srp;

// Responsibility: save the cart.
// Switching from one database to another only touches this class.
public class ShoppingCartStorage {
    private final ShoppingCart cart;

    public ShoppingCartStorage(ShoppingCart cart) {
        this.cart = cart;
    }

    public void saveToDatabase() {
        // A real app would write to a database here.
        System.out.println("Saved cart with " + cart.getProducts().size() + " items to the database");
    }
}
