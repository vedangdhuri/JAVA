// Practical 21: Map Interface using HashMap and LinkedHashMap

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class P21_MapHashMapLinkedHashMap {
    public static void main(String[] args) {
        // 1. HashMap (Key-Value pairs, unordered)
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(103, "Riya");
        hashMap.put(101, "Aman");
        hashMap.put(102, "Vedang");
        System.out.println("HashMap: " + hashMap);
        System.out.println("Value for key 102: " + hashMap.get(102));

        // 2. LinkedHashMap (Preserves insertion order)
        Map<String, Integer> linkedMap = new LinkedHashMap<>();
        linkedMap.put("Math", 90);
        linkedMap.put("Java", 95);
        linkedMap.put("DBMS", 88);
        System.out.println("\nLinkedHashMap (Insertion Order):");
        for (Map.Entry<String, Integer> entry : linkedMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
