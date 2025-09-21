package Abstraction;

abstract class Animal {
    public abstract void sound();
    public void sleep() {
        System.out.println("This animal is sleeping...");
    }
}
class Dog extends Animal {
    public void sound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}
class Cat extends Animal {
    public void sound() {
        System.out.println("Cat meows: Meow Meow!");
    }
}
