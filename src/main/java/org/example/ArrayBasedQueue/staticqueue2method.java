package org.example.ArrayBasedQueue;

public class staticqueue2method {
    int arr[];
    int size;
    int rear;
    int front;
    int capacity;

    staticqueue2method(int cap) {
        arr = new int[cap];
        size = 0;
        rear = 0;
        front = 0;
        this.capacity = cap;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear%capacity] = item;
        rear++;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int item = arr[front];
        front = (front % capacity);
        front++;
        size--;
        return item;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(arr[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}
