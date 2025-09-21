package Abstraction;

interface Animal1 {

    void sound();
    void sleep();
}
class Dog1 implements Animal1 {
    public void sound() {
        System.out.println("Dog barks: Woof Woof!");
    }

    public void sleep() {
        System.out.println("Dog is sleeping...");
    }
}
class Cat1 implements Animal1 {
    public void sound() {
        System.out.println("Cat meows: Meow Meow!");
    }

    public void sleep() {
        System.out.println("Cat is sleeping...");
    }
}



