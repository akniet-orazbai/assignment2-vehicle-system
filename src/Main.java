/** Entry point: creates vehicles and drivers, stores vehicles in an array, processes them in a loop. */
public class Main {
    public static void main(String[] args) {
        // 1. Create vehicles
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 12.5, 3);
        Car unassigned = new Car("Tesla", 2024, 4, "Electric"); // no driver: tests null safety

        // 2. Create drivers
        Driver aibek = new Driver("Aibek", "KZ12345");
        Driver dana = new Driver("Dana", "KZ67890");

        // 3. Assign drivers (Aibek drives two vehicles -> aggregation)
        car.setDriver(aibek);
        moto.setDriver(aibek);
        truck.setDriver(dana);

        // 4. Array of the superclass type holds all subclasses (polymorphism)
        Vehicle[] vehicles = { car, moto, truck, unassigned };

        // 5-6. Process each vehicle
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriver();
            System.out.println("----------------------------");
        }
    }
}
