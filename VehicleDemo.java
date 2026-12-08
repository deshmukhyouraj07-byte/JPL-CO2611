package vehicles;

abstract class Vehicle {
    String name;
    int wheels;
    double price;

    Vehicle(String name, int wheels, double price) {
        this.name = name;
        this.wheels = wheels;
        this.price = price;
    }

    abstract void showDetails();

    void start() {
        System.out.println(name + " is started");
    }
}

class Car extends Vehicle {
    int seats;

    Car(String name, double price, int seats) {
        super(name, 4, price);
        this.seats = seats;
    }

    void showDetails() {
        System.out.println("Car: " + name + ", Wheels: " + wheels + ", Seats: " + seats + ", Price: " + price);
    }
}

class Bike extends Vehicle {
    int engineCC;

    Bike(String name, double price, int engineCC) {
        super(name, 2, price);
        this.engineCC = engineCC;
    }

    void showDetails() {
        System.out.println("Bike: " + name + ", Wheels: " + wheels + ", Engine: " + engineCC + "cc, Price: " + price);
    }
}

class Truck extends Vehicle {
    double loadTons;

    Truck(String name, double price, double loadTons) {
        super(name, 6, price);
        this.loadTons = loadTons;
    }

    void showDetails() {
        System.out.println("Truck: " + name + ", Wheels: " + wheels + ", Load: " + loadTons + " tons, Price: " + price);
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle[] list = new Vehicle[3];
        list[0] = new Car("Swift", 700000, 5);
        list[1] = new Bike("Pulsar", 120000, 150);
        list[2] = new Truck("Tata", 1500000, 10);

        for (int i = 0; i < list.length; i++) {
            list[i].showDetails();
            list[i].start();
            System.out.println();
        }
    }
}
