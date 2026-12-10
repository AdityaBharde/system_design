package lld.oops.polymorphism;

public class SportsCar extends Car {
    public SportsCar(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void brake() {
        currSpeed = Math.max(0, currSpeed - 50);
        System.out.println(brand + " " + model + ": carbon-ceramic brakes, speed " + currSpeed + " km/h");
    }
}
