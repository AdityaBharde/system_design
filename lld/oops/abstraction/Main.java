package lld.oops.abstraction;

public class Main {
    public static void main(String[] args) {
        Car car = new SportsCar("Toyota", "Corolla");
        car.startEngine();
        car.shiftGear(1);
        car.accelerate(40);
        car.brake(15);
        car.stopEngine();
    }
}
