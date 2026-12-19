/** A car: has doors and a fuel type. */
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // constructor chaining
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car: engine started with a key turn. Vroom!");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car, Doors: " + doors + ", Fuel: " + fuelType);
    }
}
