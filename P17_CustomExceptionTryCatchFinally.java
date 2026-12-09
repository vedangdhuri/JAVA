// Practical 17: Exception Handling using try-catch-finally (Multiple Catch & Custom Exception)

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

public class P17_CustomExceptionTryCatchFinally {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above to vote.");
        }
        System.out.println("Eligible to vote.");
    }

    public static void main(String[] args) {
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[1]);
            checkAge(15);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } finally {
            System.out.println("Cleanup done in finally block.");
        }
    }
}
