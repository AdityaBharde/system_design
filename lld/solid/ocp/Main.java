package lld.solid.ocp;

import java.util.List;

/*
 * Open/Closed Principle: classes should be OPEN for extension
 * but CLOSED for modification.
 *
 * BAD (violates OCP): every new storage type means editing this class
 *
 *   class ShoppingCartStorage {
 *       void saveToSql(ShoppingCart cart)   { ... }
 *       void saveToMongo(ShoppingCart cart) { ... }  // added later: edited the class
 *       void saveToFile(ShoppingCart cart)  { ... }  // added later: edited it again
 *   }
 *
 * GOOD (follows OCP): one interface, one class per storage type
 *
 *   Persistence (interface)
 *     ├── SqlPersistence
 *     ├── MongoPersistence
 *     └── FilePersistence
 *
 * Adding Redis later = a new RedisPersistence class.
 * No existing class is touched.
 */
public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("Laptop", 55000));
        cart.addProduct(new Product("Mouse", 799.50));

        List<Persistence> stores = List.of(
                new SqlPersistence(),
                new MongoPersistence(),
                new FilePersistence()
        );

        for (Persistence store : stores) {
            store.save(cart);
        }
    }
}
