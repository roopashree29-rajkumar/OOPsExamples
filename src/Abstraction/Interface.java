package Abstraction;

public class Interface {
    public static void main(String[] args) {
        Animal1 myDog = new Dog1();
        Animal1 myCat = new Cat1();

        myDog.sound();
        myDog.sleep();

        myCat.sound();
        myCat.sleep();
    }
}
