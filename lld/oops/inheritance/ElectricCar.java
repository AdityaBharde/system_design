package lld.oops.inheritance;

// ElectricCar IS-A Car: it has no gears, but it has a battery.
public class ElectricCar extends Car {
    private int batteryLevel = 100;

    public ElectricCar(String brand, String model) {
        super(brand, model);
    }

    // New behaviour that only ElectricCar has.
    public void chargeBattery() {
        batteryLevel = 100;
        System.out.println(brand + " " + model + ": battery charged to 100%");
    }

    // Override: an electric car uses battery when it accelerates.
    @Override
    public void accelerate(int amount) {
        if (batteryLevel <= 0) {
            System.out.println("Cannot accelerate: battery is empty");
            return;
        }
        batteryLevel = Math.max(0, batteryLevel - amount / 10);
        super.accelerate(amount);
        System.out.println("Battery: " + batteryLevel + "%");
    }
}
