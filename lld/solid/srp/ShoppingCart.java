package lld.solid.srp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Responsibility: manage the items in the cart and calculate the total.
// It does NOT print invoices or save to a database.
public class ShoppingCart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }
}
