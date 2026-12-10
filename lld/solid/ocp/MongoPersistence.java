package lld.solid.ocp;

public class MongoPersistence implements Persistence {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saved cart (" + cart.getProducts().size() + " items) to MongoDB");
    }
}
