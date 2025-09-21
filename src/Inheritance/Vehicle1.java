package Inheritance;

public class Vehicle1 {
    void start() {
        System.out.println("Vehicle is starting");
    }
    void stop() {
        System.out.println("Vehicle is stopping");
    }
}


class Car1 extends Vehicle1 {
    void honk() {
        System.out.println("Car is honking");
    }
}


class ElectricCar extends Car1 {
    void chargeBattery() {
        System.out.println("ElectricCar is charging");
    }
}
