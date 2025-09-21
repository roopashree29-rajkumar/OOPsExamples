package Inheritance;

public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.honk();
        car.stop();

        Bike bike = new Bike();
        bike.start();
        bike.kickStart();
        bike.stop();

        Bus bus = new Bus();
        bus.start();
        bus.carryPassengers();
        bus.stop();
    }
}
