package lld.oops.abstraction;

public class SportsCar extends Car {
    private String brand;
    private String model;
    private boolean isEngineOn;
    private int currSpeed;
    private int currGear;

    public SportsCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void startEngine() {
        isEngineOn = true;
        System.out.println(brand + " " + model + ": engine started");
    }

    @Override
    public void shiftGear(int gear) {
        if (!isEngineOn) {
            System.out.println("Cannot shift gear: engine is off");
            return;
        }
        currGear = gear;
        System.out.println("Shifted to gear " + currGear);
    }

    @Override
    public void accelerate(int amount) {
        if (!isEngineOn) {
            System.out.println("Cannot accelerate: engine is off");
            return;
        }
        currSpeed += amount;
        System.out.println("Accelerating, speed: " + currSpeed + " km/h");
    }

    @Override
    public void brake(int amount) {
        currSpeed = Math.max(0, currSpeed - amount);
        System.out.println("Braking, speed: " + currSpeed + " km/h");
    }

    @Override
    public void stopEngine() {
        isEngineOn = false;
        currSpeed = 0;
        currGear = 0;
        System.out.println(brand + " " + model + ": engine stopped");
    }
}
