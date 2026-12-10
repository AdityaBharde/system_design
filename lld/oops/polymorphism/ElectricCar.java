package lld.oops.polymorphism;

public class ElectricCar extends Car {
    private int batteryLevel = 80;

    public ElectricCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void brake() {
        currSpeed = Math.max(0, currSpeed - 30);
        batteryLevel = Math.min(100, batteryLevel + 2);
        System.out.println(brand + " " + model + ": regenerative brakes, speed " + currSpeed
                + " km/h, battery " + batteryLevel + "%");
    }
}
