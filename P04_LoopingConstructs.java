// Practical 4: Looping Constructs (while, do-while, for)

public class P04_LoopingConstructs {
    public static void main(String[] args) {
        // a) Reverse of a number using while loop
        int num = 1234, rev = 0, temp = num;
        while (temp != 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp /= 10;
        }
        System.out.println("a) Reverse of " + num + " = " + rev);

        // b) Prime number check using do-while loop
        int p = 29;
        boolean isPrime = p > 1;
        int i = 2;
        if (p > 2) {
            do {
                if (p % i == 0) {
                    isPrime = false;
                    break;
                }
                i++;
            } while (i <= p / 2);
        }
        System.out.println("b) " + p + " is prime? " + isPrime);

        // c) nth term of Fibonacci sequence using for loop
        int n = 7; // 0, 1, 1, 2, 3, 5, 8 -> 7th term (1-indexed) = 8
        int first = 0, second = 1, nthTerm = 0;
        if (n == 1) {
            nthTerm = first;
        } else if (n == 2) {
            nthTerm = second;
        } else {
            for (int k = 3; k <= n; k++) {
                nthTerm = first + second;
                first = second;
                second = nthTerm;
            }
        }
        System.out.println("c) " + n + "th term of Fibonacci sequence = " + nthTerm);
    }
}
