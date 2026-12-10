package lld.oops.inheritance;

// ManualCar IS-A Car: it gets every field and method of Car,
// and adds what only a manual car has: gears.
public class ManualCar extends Car {
    private int currGear;

    public ManualCar(String brand, String model) {
        super(brand, model); // calls the Car constructor
    }

    // New behaviour that only ManualCar has.
    public void shiftGear(int gear) {
        if (!isEngineOn) {
            System.out.println("Cannot shift gear: engine is off");
            return;
        }
        currGear = gear;
        System.out.println("Shifted to gear " + currGear);
    }

    // Override: change inherited behaviour, then reuse the parent's version.
    @Override
    public void stopEngine() {
        currGear = 0;
        super.stopEngine();
    }
}
