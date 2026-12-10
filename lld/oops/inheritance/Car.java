package lld.oops.inheritance;

// Parent class: holds what every car has in common.
public class Car {
    // protected: visible to subclasses, hidden from everyone else.
    protected final String brand;
    protected final String model;
    protected boolean isEngineOn;
    protected int currSpeed;

    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + ": engine started");
    }

    public void accelerate(int amount) {
        if (!isEngineOn) {
            System.out.println("Cannot accelerate: engine is off");
            return;
        }
        currSpeed += amount;
        System.out.println("Accelerating, speed: " + currSpeed + " km/h");
    }

    public void brake(int amount) {
        currSpeed = Math.max(0, currSpeed - amount);
        System.out.println("Braking, speed: " + currSpeed + " km/h");
    }

    public void stopEngine() {
        isEngineOn = false;
        currSpeed = 0;
        System.out.println(brand + " " + model + ": engine stopped");
    }
}
