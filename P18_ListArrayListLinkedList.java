// Practical 18: List Interface using ArrayList and LinkedList

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class P18_ListArrayListLinkedList {
    public static void main(String[] args) {
        // 1. ArrayList
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        arrayList.remove("C++");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Element at index 0: " + arrayList.get(0));

        // 2. LinkedList
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(1, 15);
        System.out.println("LinkedList: " + linkedList);
    }
}
