/** A motorcycle: may have a sidecar. */
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); // constructor chaining
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle: engine started with the kick/button. Brrrm!");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle, Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
