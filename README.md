# Assignment 2 — Vehicle Management System

Object-Oriented Programming in Java: inheritance, abstraction, composition/aggregation.

## A. Project Overview

The Vehicle Management System models different kinds of vehicles (cars, motorcycles, trucks) and the drivers who operate them. The program creates several vehicles, assigns drivers, stores all vehicles in one array and processes them in a loop.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle` and reuse its fields and methods.
- **Abstraction:** `Vehicle` is abstract. It declares `startEngine()` and `stopEngine()` without a body, so every subclass must implement them. It also has the concrete method `displayInfo()`.
- **Association (composition/aggregation):** each `Vehicle` holds a reference to a `Driver`. The `Driver` is created outside the vehicle and passed in, so one `Driver` can be shared by many vehicles (aggregation). In `Main`, Aibek drives both the car and the motorcycle.
- **Polymorphism:** a `Vehicle[]` array stores different subclasses, and the correct overridden method is called at runtime.

## B. Class Hierarchy

```
            Vehicle (abstract) ---- has-a ----> Driver
           /    |     \
        Car  Motorcycle  Truck
```

UML diagram: [docs/uml-diagram.png](docs/uml-diagram.png)

| Class | Extra fields | Notes |
|---|---|---|
| `Vehicle` (abstract) | `brand`, `year`, `driver` | abstract `startEngine()`, `stopEngine()`; concrete `displayInfo()`, `displayDriver()` |
| `Car` | `doors`, `fuelType` | calls `super(brand, year)` |
| `Motorcycle` | `hasSidecar` | calls `super(brand, year)` |
| `Truck` | `capacity`, `numAxles` | calls `super(brand, year)` |
| `Driver` | `name`, `licenseNumber` | `displayDriverInfo()` |

**Overridden methods:** every subclass overrides `startEngine()` and `stopEngine()` with its own message. They also override `displayInfo()`, calling `super.displayInfo()` first and then printing their own fields.

**Access modifiers:**
- `private` — `brand`, `driver` and all subclass fields. They are reached only through getters/setters (encapsulation).
- `protected` — `year` in `Vehicle`, so subclasses (and the same package) can use it directly.
- default (package-private) — all classes live in the same package and are used without extra modifiers on the classes themselves.
- `public` — constructors and methods that form the class interface.

## C. Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

Program output (four vehicles, including one without a driver to test null safety):

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance simplified the design because the shared data and behavior (`brand`, `year`, `displayInfo()`, driver handling) are written once in `Vehicle`. The subclasses only add what is specific to them. Adding a new vehicle type would need just a new subclass, with no changes to the loop in `Main`. Making `Vehicle` abstract also guarantees that no subclass can forget to implement `startEngine()` and `stopEngine()`.

Method overriding let each vehicle customize its behavior while being used through the same `Vehicle` type. The loop calls `startEngine()` on every element of the array, and Java picks the right version for a car, motorcycle or truck. The hardest part was choosing access levels: `protected` makes subclass code easier, but it also exposes the field to the whole package, which weakens encapsulation. That is why most fields were kept `private` with getters, and `protected` was used only for `year`. Package-private access was easy to use by accident, so keeping everything in one package and marking members explicitly helped avoid confusion.

## Testing

Checked manually by running `Main`:
- each subclass is created and used independently;
- overridden `startEngine()`/`stopEngine()` print the subclass-specific message;
- `super(brand, year)` works: `displayInfo()` shows the correct brand and year;
- one `Driver` shared by two vehicles; a vehicle without a driver does not crash the program;
- the `Vehicle[]` array holds `Car`, `Motorcycle` and `Truck`, and the loop runs without errors.
