// Practical 2: Arithmetic, Relational, Logical, Bitwise, and Other Operators

public class P02_OperatorsDemo {
    public static void main(String[] args) {
        int a = 10, b = 3;

        // 1. Arithmetic Operators
        System.out.println("--- Arithmetic Operators ---");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // 2. Relational Operators
        System.out.println("\n--- Relational Operators ---");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // 3. Logical Operators
        boolean x = true, y = false;
        System.out.println("\n--- Logical Operators ---");
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x    : " + (!x));

        // 4. Bitwise Operators
        int p = 5, q = 3; // 5 = 0101, 3 = 0011
        System.out.println("\n--- Bitwise Operators ---");
        System.out.println("p & q  = " + (p & q));   // 0001 = 1
        System.out.println("p | q  = " + (p | q));   // 0111 = 7
        System.out.println("p ^ q  = " + (p ^ q));   // 0110 = 6
        System.out.println("~p     = " + (~p));
        System.out.println("p << 1 = " + (p << 1));  // 10
        System.out.println("p >> 1 = " + (p >> 1));  // 2

        // 5. Other Operators (Assignment, Increment/Decrement, Ternary)
        System.out.println("\n--- Other Operators ---");
        int c = 10;
        c += 5;
        System.out.println("Assignment (c += 5): " + c);
        System.out.println("Post-increment (c++): " + (c++));
        System.out.println("Pre-decrement (--c): " + (--c));
        String result = (a > b) ? "a is greater" : "b is greater";
        System.out.println("Ternary result: " + result);
    }
}
