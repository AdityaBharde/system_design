package lld.oops.polymorphism;

public class Car {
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

    // --- Compile-time polymorphism (method overloading) ---
    // Same method name, different parameters. Java picks the version
    // while compiling, based on the arguments you pass.

    public void accelerate() {
        accelerate(20); // default amount
    }

    public void accelerate(int amount) {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + ": cannot accelerate, engine is off");
            return;
        }
        currSpeed += amount;
        System.out.println(brand + " " + model + ": accelerating, speed " + currSpeed + " km/h");
    }

    public void accelerate(int amount, boolean isNitro) {
        accelerate(isNitro ? amount * 2 : amount);
    }

    // --- Runtime polymorphism (method overriding) ---
    // Each subclass overrides this. Which version runs is decided while
    // the program runs, based on the real object, not the variable type.

    public void brake() {
        currSpeed = Math.max(0, currSpeed - 20);
        System.out.println(brand + " " + model + ": normal brakes, speed " + currSpeed + " km/h");
    }

    public void stopEngine() {
        isEngineOn = false;
        currSpeed = 0;
        System.out.println(brand + " " + model + ": engine stopped");
    }
}
