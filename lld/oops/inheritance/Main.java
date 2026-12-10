package lld.oops.inheritance;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Manual car ---");
        ManualCar manual = new ManualCar("Maruti", "Swift");
        manual.startEngine();   // inherited from Car
        manual.shiftGear(1);    // ManualCar's own method
        manual.accelerate(30);  // inherited from Car
        manual.brake(10);       // inherited from Car
        manual.stopEngine();    // overridden in ManualCar

        System.out.println("--- Electric car ---");
        ElectricCar electric = new ElectricCar("Tesla", "Model 3");
        electric.startEngine();   // inherited from Car
        electric.accelerate(80);  // overridden in ElectricCar
        electric.brake(80);       // inherited from Car
        electric.stopEngine();    // inherited from Car
        electric.chargeBattery(); // ElectricCar's own method
    }
}
