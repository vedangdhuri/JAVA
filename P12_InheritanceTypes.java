// Practical 12: Inheritance (Single, Multilevel, Hierarchical, Hybrid)

// Base class
class Animal {
    void eat() {
        System.out.println("Animal eats food.");
    }
}

// a) Single Inheritance: Dog -> Animal
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks.");
    }
}

// b) Multilevel Inheritance: Puppy -> Dog -> Animal
class Puppy extends Dog {
    void weep() {
        System.out.println("Puppy weeps.");
    }
}

// c) Hierarchical Inheritance: Cat -> Animal (alongside Dog -> Animal)
class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows.");
    }
}

// d) Hybrid Inheritance (Class + Interface)
interface Pet {
    void play();
}

class PetDog extends Dog implements Pet {
    public void play() {
        System.out.println("PetDog plays fetch.");
    }
}

public class P12_InheritanceTypes {
    public static void main(String[] args) {
        System.out.println("--- a) Single Inheritance ---");
        Dog d = new Dog();
        d.eat();
        d.bark();

        System.out.println("\n--- b) Multilevel Inheritance ---");
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.weep();

        System.out.println("\n--- c) Hierarchical Inheritance ---");
        Cat c = new Cat();
        c.eat();
        c.meow();

        System.out.println("\n--- d) Hybrid Inheritance ---");
        PetDog pd = new PetDog();
        pd.eat();
        pd.bark();
        pd.play();
    }
}
