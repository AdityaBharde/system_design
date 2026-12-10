package lld.oops.encapsulation;

public class SportsCar {
    private static final int MAX_GEAR = 6;
    private static final int MAX_SPEED = 320;

    // All state is private: nothing outside this class can change it directly.
    private final String brand;
    private final String model;
    private boolean isEngineOn;
    private int currSpeed;
    private int currGear;

    public SportsCar(String brand, String model) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("brand is required");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("model is required");
        }
        this.brand = brand;
        this.model = model;
    }

    // Getters: read-only access to the state.
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isEngineOn() {
        return isEngineOn;
    }

    public int getCurrSpeed() {
        return currSpeed;
    }

    public int getCurrGear() {
        return currGear;
    }

    // No setters for speed, gear or engine state: they change only through
    // these methods, which enforce the rules.
    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + ": engine started");
    }

    public void shiftGear(int gear) {
        if (!isEngineOn) {
            System.out.println("Cannot shift gear: engine is off");
            return;
        }
        if (gear < 0 || gear > MAX_GEAR) {
            System.out.println("Invalid gear: " + gear);
            return;
        }
        currGear = gear;
        System.out.println("Shifted to gear " + currGear);
    }

    public void accelerate(int amount) {
        if (!isEngineOn) {
            System.out.println("Cannot accelerate: engine is off");
            return;
        }
        if (currGear == 0) {
            System.out.println("Cannot accelerate: car is in neutral");
            return;
        }
        if (amount <= 0) {
            System.out.println("Acceleration must be positive");
            return;
        }
        currSpeed = Math.min(MAX_SPEED, currSpeed + amount);
        System.out.println("Accelerating, speed: " + currSpeed + " km/h");
    }

    public void brake(int amount) {
        if (amount <= 0) {
            System.out.println("Brake amount must be positive");
            return;
        }
        currSpeed = Math.max(0, currSpeed - amount);
        System.out.println("Braking, speed: " + currSpeed + " km/h");
    }

    public void stopEngine() {
        if (currSpeed > 0) {
            System.out.println("Cannot stop engine while moving");
            return;
        }
        isEngineOn = false;
        currGear = 0;
        System.out.println(brand + " " + model + ": engine stopped");
    }
}
