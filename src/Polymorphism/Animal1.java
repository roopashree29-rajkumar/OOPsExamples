package Polymorphism;

class Animal1 {
    void sound() {
        System.out.println("Animal1 makes a sound");
    }
}

class Dog extends Animal1 {

    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal1 {

    void sound() {
        System.out.println("Cat meows");
    }
}


