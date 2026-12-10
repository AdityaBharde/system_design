package lld.solid.ocp;

public class SqlPersistence implements Persistence {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saved cart (" + cart.getProducts().size() + " items) to SQL database");
    }
}
