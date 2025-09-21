package Inheritance;

class vehicle2 {
    void start() {
        System.out.println("Vehicle is starting");
    }
    void stop() {
        System.out.println("Vehicle is stopping");
    }
}


class Car2 extends Vehicle {
    void honk() {
        System.out.println("Car is honking");
    }
}

class Bike extends Vehicle {
    void kickStart() {
        System.out.println("Bike is kick-started");
    }
}

class Bus extends Vehicle {
    void carryPassengers() {
        System.out.println("Bus is carrying passengers");
    }
}
