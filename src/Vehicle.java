/**
 * Abstract base class for all vehicles.
 * Demonstrates data abstraction, encapsulation and association with Driver.
 */
public abstract class Vehicle {
    // private: only Vehicle itself can touch it (accessed via getter)
    private String brand;
    // protected: visible to subclasses and classes in the same package
    protected int year;
    // association: a vehicle may have a driver (can be null)
    private Driver driver;

    /** Initializes brand and year. Called by subclasses through super(...). */
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    /** Each concrete vehicle starts its engine differently. */
    public abstract void startEngine();

    /** Each concrete vehicle stops its engine differently. */
    public abstract void stopEngine();

    /** Concrete method shared by all vehicles. */
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    /** Assigns a driver; the same Driver object can be shared by many vehicles. */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /** Prints driver info, safely handling the case when no driver is assigned. */
    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned to " + brand + ".");
        }
    }
}
