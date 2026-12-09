// Practical 19: Set Interface using HashSet and TreeSet

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class P19_SetHashSetTreeSet {
    public static void main(String[] args) {
        // 1. HashSet (No duplicates, unordered)
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Banana");
        hashSet.add("Apple");
        hashSet.add("Mango");
        hashSet.add("Apple"); // Duplicate ignored
        System.out.println("HashSet: " + hashSet);
        System.out.println("Contains Apple? " + hashSet.contains("Apple"));

        // 2. TreeSet (No duplicates, sorted order)
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(40);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(10); // Duplicate ignored
        System.out.println("TreeSet (Sorted): " + treeSet);
    }
}
