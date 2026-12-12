package VehicleDemo;

import java.util.*;

class Vehicle {
    protected String ownername;
    protected String vehiclenumber;
    protected String vehicletype;

    Vehicle(String ownername, String vehiclenumber, String vehicletype) {
        this.ownername = ownername;
        this.vehiclenumber = vehiclenumber;
        this.vehicletype = vehicletype;
    }
}

class ServiceVehicle extends Vehicle {
    protected String servicecentername;
    protected String servicecategory;

    ServiceVehicle(String ownername, String vehiclenumber, String vehicletype,
                   String servicecentername, String servicecategory) {
        super(ownername, vehiclenumber, vehicletype);
        this.servicecentername = servicecentername;
        this.servicecategory = servicecategory;
    }

    void updatedservicecategory(String category) {
        if (category != null && !category.trim().isEmpty()) {
            servicecategory = category;
            System.out.println("Category updated successfully");
        } else {
            System.out.println("Invalid category");
        }
    }

    void updatedservicecenter(String center) {
        if (center != null && !center.trim().isEmpty()) {
            servicecentername = center;
            System.out.println("Center updated successfully");
        } else {
            System.out.println("Invalid center");
        }
    }

    void displayProfile() {
        System.out.println("\nVehicle Details");
        System.out.println("Owner: " + ownername);
        System.out.println("Vehicle Number: " + vehiclenumber);
        System.out.println("Vehicle Type: " + vehicletype);
        System.out.println("Service Center: " + servicecentername);
        System.out.println("Service Category: " + servicecategory);
    }
}

public class VehicleDemo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter owner name: ");
        String name = sc.nextLine();
        System.out.print("Enter vehicle number: ");
        String number = sc.nextLine();
        System.out.print("Enter vehicle type: ");
        String type = sc.nextLine();
        System.out.print("Enter service center name: ");
        String center = sc.nextLine();
        System.out.print("Enter service category: ");
        String category = sc.nextLine();

        if (name.trim().isEmpty() || number.trim().isEmpty() || type.trim().isEmpty() ||
            center.trim().isEmpty() || category.trim().isEmpty()) {
            System.out.println("Invalid or empty details");
            sc.close();
            return;
        }

        ServiceVehicle obj = new ServiceVehicle(name, number, type, center, category);
        System.out.println("Vehicle Profile Created");

        int choice;
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Update Service Category");
            System.out.println("2. Update Service Center");
            System.out.println("3. View Profile");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid menu number");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter new category: ");
                    String newcategory = sc.nextLine();
                    obj.updatedservicecategory(newcategory);
                    break;

                case 2:
                    System.out.print("Enter new service center: ");
                    String newcenter = sc.nextLine();
                    obj.updatedservicecenter(newcenter); // Fixed method call
                    break;

                case 3:
                    obj.displayProfile();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}