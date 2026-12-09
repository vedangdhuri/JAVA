// Practical 15: Abstraction using Abstract Classes and Interfaces (Multiple Inheritance)

// Abstract class
abstract class Vehicle {
    abstract void start();

    void fuelType() {
        System.out.println("Uses Petrol or Electricity.");
    }
}

// Interfaces for Multiple Inheritance
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class SmartCar extends Vehicle implements Camera, MusicPlayer {
    @Override
    void start() {
        System.out.println("SmartCar started with push button.");
    }

    @Override
    public void takePhoto() {
        System.out.println("Dashcam taking photo.");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music in SmartCar.");
    }
}

public class P15_AbstractionAndMultipleInheritance {
    public static void main(String[] args) {
        SmartCar car = new SmartCar();
        car.start();
        car.fuelType();
        car.takePhoto();
        car.playMusic();
    }
}
