package com.paypal;

/**
 * Hello world!
 */
// Superclass (Parent Class)
class Animal {
    String name;

    public void eat() {
        System.out.println(name + " is eating.");
    }
}

// Subclass (Child Class) inheriting from Animal
class Dog extends Animal {
    public void bark() {
        System.out.println(name + " is barking.");
    }
}

public class App {
    public static void main(String[] args) {
        // Create an object of the subclass
        Dog myDog = new Dog();

        // Set inherited property
        myDog.name = "Buddy";

        // Call inherited method
        myDog.eat();

        // Call method specific to the subclass
        myDog.bark();
    }
}