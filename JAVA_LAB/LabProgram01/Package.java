package LabProgram01;

class Vehicle {
    String brand;
    String model;
    int year;
    double price;

    public Vehicle() {
        this.brand = "Generic";
        this.model = "Standard";
        this.year = 2026;
        this.price = 0.0;
    }
    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.year = 2026;
        this.price = 0.0;
    }

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = 0.0;
    }

    public Vehicle(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Year  : " + year);
        System.out.println("Price : Rs. " + price);
        System.out.println("---------------------------");
    }
}

public class Package {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle();
        Vehicle v2 = new Vehicle("BMW", "x7");
        Vehicle v3 = new Vehicle("Lamborghini", "Urus SE", 2025);
        Vehicle v4 = new Vehicle("Land Rover", "Defender", 2026, 2.62);

        System.out.println("Vehicle 1 (Default Constructor)");
        v1.displayInfo();
        System.out.println("Vehicle 2 (Overloaded: 2 Parameters)");
        v2.displayInfo();
        System.out.println("Vehicle 3 (Overloaded: 3 Parameters)");
        v3.displayInfo();
        System.out.println("Vehicle 4 (Fully Parameterised: 4 Parameters)");
        v4.displayInfo();
    }
}

