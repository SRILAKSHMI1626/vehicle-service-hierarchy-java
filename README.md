# Vehicle Ownership & Service Hierarchy System

A menu-driven Java console application that manages vehicle ownership and service center records using Object-Oriented Programming (OOP) principles.

## Features
- **Vehicle Profile Registration:** Captures owner name, vehicle number, vehicle type, service center name, and service category.
- **Update Service Category:** Updates the assigned service category with input validation.
- **Update Service Center:** Modifies the assigned service center name without overwriting valid data on empty inputs.
- **View Vehicle Profile:** Displays complete vehicle ownership and maintenance details.

## OOP Concepts Used
- **Inheritance (`extends`):** `ServiceVehicle` inherits common vehicle attributes (`ownername`, `vehiclenumber`, `vehicletype`) from the base `Vehicle` class.
- **Constructor Chaining (`super`):** Initializes parent class fields from the derived class constructor.
- **Encapsulation (`protected`):** Protects base class variables while allowing controlled access in the subclass.
- **Input Validation:** Rejects empty or whitespace-only entries using `trim().isEmpty()` and safely handles invalid menu inputs.

## Project Structure
```text
vehicle-service-hierarchy-java/
└── VehicleDemo.java
```

## How to Run
1. **Clone the repository:**
   ```bash
   git clone https://github.com/SRILAKSHMI1626/vehicle-service-hierarchy-java.git
   cd vehicle-service-hierarchy-java
   ```
2. **Compile and run:**
   ```bash
   javac -d . VehicleDemo.java
   java VehicleDemo.VehicleDemo
   ```

## Sample Input & Output
```text
Enter owner name: Rohan
Enter vehicle number: AP09TX5567
Enter vehicle type: Bike
Enter service center name: Metro Motors
Enter service category: General Service
Vehicle Profile Created

--- Menu ---
1. Update Service Category
2. Update Service Center
3. View Profile
4. Exit
Enter choice: 3

Vehicle Details
Owner: Rohan
Vehicle Number: AP09TX5567
Vehicle Type: Bike
Service Center: Metro Motors
Service Category: General Service
```
