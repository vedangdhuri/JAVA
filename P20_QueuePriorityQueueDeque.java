// Practical 20: Queue Interface using PriorityQueue and Deque

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class P20_QueuePriorityQueueDeque {
    public static void main(String[] args) {
        // 1. PriorityQueue (Natural ordering - min-heap)
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        System.out.println("PriorityQueue: " + pq);
        System.out.println("Peek (smallest): " + pq.peek());
        System.out.println("Poll: " + pq.poll());
        System.out.println("After poll: " + pq);

        // 2. Deque using ArrayDeque (Double-ended queue)
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        deque.addFirst("NewFront");
        System.out.println("\nDeque: " + deque);
        System.out.println("Removed First: " + deque.removeFirst());
        System.out.println("Removed Last: " + deque.removeLast());
        System.out.println("Remaining Deque: " + deque);
    }
}
