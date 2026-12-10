package lld.oops.polymorphism;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Compile-time polymorphism (overloading) ---");
        Car car = new Car("Maruti", "Swift");
        car.startEngine();
        car.accelerate();          // no args      -> accelerate()
        car.accelerate(30);        // one int      -> accelerate(int)
        car.accelerate(30, true);  // int, boolean -> accelerate(int, boolean)

        System.out.println();
        System.out.println("--- Runtime polymorphism (overriding) ---");
        // Every variable has type Car, but each holds a different kind of car.
        List<Car> cars = List.of(
                new Car("Maruti", "Swift"),
                new SportsCar("Ferrari", "F8"),
                new ElectricCar("Tesla", "Model 3")
        );

        // Same call on every car; each one brakes in its own way.
        for (Car c : cars) {
            c.startEngine();
            c.accelerate(100);
            c.brake();
            c.stopEngine();
            System.out.println();
        }
    }
}
