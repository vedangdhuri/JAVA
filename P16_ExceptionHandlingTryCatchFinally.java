// Practical 16: Exception Handling using try-catch-finally blocks

public class P16_ExceptionHandlingTryCatchFinally {
    public static void main(String[] args) {
        int a = 10, b = 0;

        try {
            int result = a / b; // Throws ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: Cannot divide by zero!");
        } finally {
            System.out.println("Finally block always executes.");
        }

        System.out.println("Program continues normally.");
    }
}
