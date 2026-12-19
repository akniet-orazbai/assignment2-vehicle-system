/** A truck: has a load capacity (tons) and a number of axles. */
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); // constructor chaining
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck: diesel engine started. Rumble...");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck: engine stopped, air brakes engaged.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck, Capacity: " + capacity + " t, Axles: " + numAxles);
    }
}
