package Abstraction;

public class AbstractionExample {
    public static void main(String[] args) {
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        myDog.sound();
        myDog.sleep();

        myCat.sound();
        myCat.sleep();
    }
}

