// Practical 5: Methods and Recursion

public class P05_MethodsAndRecursion {
    // Simple method without return value
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // Method with return value
    static int add(int a, int b) {
        return a + b;
    }

    // Recursive method to find factorial
    static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        greet("Student");
        System.out.println("Sum of 15 and 25 = " + add(15, 25));

        int num = 5;
        System.out.println("Factorial of " + num + " (using recursion) = " + factorial(num));
    }
}
