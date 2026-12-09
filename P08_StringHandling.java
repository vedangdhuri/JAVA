// Practical 8: String Handling using String, StringBuffer, and StringBuilder

public class P08_StringHandling {
    public static void main(String[] args) {
        // 1. String (Immutable)
        String s = "Java Programming";
        System.out.println("--- String ---");
        System.out.println("Length: " + s.length());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Substring(0, 4): " + s.substring(0, 4));
        System.out.println("Contains 'Java': " + s.contains("Java"));

        // 2. StringBuffer (Mutable, Thread-safe)
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        sb.insert(5, " Java");
        System.out.println("\n--- StringBuffer ---");
        System.out.println("After append & insert: " + sb);
        sb.reverse();
        System.out.println("Reversed: " + sb);

        // 3. StringBuilder (Mutable, Faster, Non-synchronized)
        StringBuilder sbl = new StringBuilder("Parul");
        sbl.append(" University");
        sbl.replace(0, 5, "PIET");
        System.out.println("\n--- StringBuilder ---");
        System.out.println("After append & replace: " + sbl);
    }
}
