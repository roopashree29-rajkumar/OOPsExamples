package Inheritance;

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar();
        tesla.start();
        tesla.honk();
        tesla.chargeBattery();
        tesla.stop();
    }
}
