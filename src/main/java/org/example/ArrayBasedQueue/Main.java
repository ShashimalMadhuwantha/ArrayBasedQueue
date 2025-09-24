package org.example.ArrayBasedQueue;

public class Main {
    public static void main(String[] args) {
        staticQueue queue = new staticQueue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60); // Output: Queue is full



        System.out.println("Dequeued: " + queue.dequeue()); // Output: Dequeued: 10
        queue.display();

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());


    }
}