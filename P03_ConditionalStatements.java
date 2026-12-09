// Practical 3: Conditional Statements (if..else, else-if ladder, nested if..else, switch)

public class P03_ConditionalStatements {
    public static void main(String[] args) {
        // a) Even or Odd using if..else
        int num = 17;
        System.out.println("--- a) Even or Odd ---");
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }

        // b) Roots of Quadratic Equation (ax^2 + bx + c = 0) using else-if ladder
        System.out.println("\n--- b) Roots of Quadratic Equation ---");
        double a = 1, b = -5, c = 6;
        double d = b * b - 4 * a * c;
        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Two real and distinct roots: " + r1 + " and " + r2);
        } else if (d == 0) {
            double r = -b / (2 * a);
            System.out.println("Two real and equal roots: " + r);
        } else {
            double real = -b / (2 * a);
            double imag = Math.sqrt(-d) / (2 * a);
            System.out.println("Complex roots: " + real + " + " + imag + "i and " + real + " - " + imag + "i");
        }

        // c) Largest of three numbers using nested if..else
        System.out.println("\n--- c) Largest of Three Numbers ---");
        int n1 = 25, n2 = 42, n3 = 18;
        if (n1 >= n2) {
            if (n1 >= n3) {
                System.out.println("Largest: " + n1);
            } else {
                System.out.println("Largest: " + n3);
            }
        } else {
            if (n2 >= n3) {
                System.out.println("Largest: " + n2);
            } else {
                System.out.println("Largest: " + n3);
            }
        }

        // d) Week day using switch statement
        System.out.println("\n--- d) Week Day using switch ---");
        int day = 4;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid day");
        }
    }
}
