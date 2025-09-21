package ClassObject;

public class Main {
    public static void main(String[] args) {


        Car car1 = new Car();
        car1.model = "Maruti swift";
        car1.color = "red";
        car1.year = 2025;
        System.out.println("Display details OF c1:");
        car1.displayDetails();

        Car car2 = new Car();
        car2.model = "audi";
        car2.color = "black";
        car2.year = 2024;
        System.out.println("Display details OF c1:");
        car2.displayDetails();
    }
}

