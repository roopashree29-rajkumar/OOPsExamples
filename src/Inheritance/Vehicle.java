package Inheritance;

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
    void stop() {
        System.out.println("Vehicle is stopping");
    }
}


class Car extends Vehicle {
    void honk() {
        System.out.println("Car is honking");
    }
}