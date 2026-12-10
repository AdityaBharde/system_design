package lld.oops.encapsulation;

public class Main {
    public static void main(String[] args) {
        SportsCar car = new SportsCar("Ferrari", "F8");

        // car.currSpeed = 500;  // won't compile: currSpeed is private

        car.startEngine();
        car.accelerate(50);   // rejected: still in neutral
        car.shiftGear(2);
        car.accelerate(500);  // capped at the max speed
        car.stopEngine();     // rejected: car is moving
        car.brake(400);
        car.stopEngine();

        System.out.println(car.getBrand() + " " + car.getModel()
                + " | engine on: " + car.isEngineOn()
                + " | speed: " + car.getCurrSpeed()
                + " | gear: " + car.getCurrGear());
    }
}
