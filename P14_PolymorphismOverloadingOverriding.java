// Practical 14: Polymorphism (Method Overloading and Method Overriding)

class Calculator {
    // Method Overloading (Compile-time Polymorphism)
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Shape {
    void draw() {
        System.out.println("Drawing a generic shape");
    }
}

class Circle extends Shape {
    // Method Overriding (Runtime Polymorphism)
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

public class P14_PolymorphismOverloadingOverriding {
    public static void main(String[] args) {
        // Compile-time Polymorphism
        Calculator calc = new Calculator();
        System.out.println("add(5, 10) = " + calc.add(5, 10));
        System.out.println("add(5, 10, 15) = " + calc.add(5, 10, 15));

        // Runtime Polymorphism
        Shape s = new Circle();
        s.draw();
    }
}
