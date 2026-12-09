// Practical 1: Hello World, Java Program Structure, Variables, Data Types, and Type Casting

public class P01_HelloWorldVariablesTypeCasting {
    public static void main(String[] args) {
        // 1. Hello World
        System.out.println("Hello World!");

        // 2. Variables and Primitive Data Types
        int age = 20;
        double marks = 89.75;
        char grade = 'A';
        boolean isPassed = true;
        String name = "Vedang";

        System.out.println("\n--- Variables & Data Types ---");
        System.out.println("Name (String): " + name);
        System.out.println("Age (int): " + age);
        System.out.println("Marks (double): " + marks);
        System.out.println("Grade (char): " + grade);
        System.out.println("Passed (boolean): " + isPassed);

        // 3. Implicit Type Casting (Widening: int -> double)
        int num = 25;
        double wideNum = num;
        System.out.println("\n--- Implicit Type Casting (Widening) ---");
        System.out.println("int value: " + num + " -> double value: " + wideNum);

        // 4. Explicit Type Casting (Narrowing: double -> int)
        double price = 99.95;
        int narrowPrice = (int) price;
        System.out.println("\n--- Explicit Type Casting (Narrowing) ---");
        System.out.println("double value: " + price + " -> int value: " + narrowPrice);
    }
}
