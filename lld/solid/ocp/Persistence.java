package lld.solid.ocp;

// The abstraction that stays CLOSED for modification.
// New storage types are added by implementing it (OPEN for extension).
public interface Persistence {
    void save(ShoppingCart cart);
}
