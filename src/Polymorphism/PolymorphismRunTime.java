package Polymorphism;

public class PolymorphismRunTime {
    public static void main(String[] args) {


        Animal1 a1 = new Dog();
        Animal1 a2 = new Cat();

        a1.sound();
        a2.sound();
    }
}

