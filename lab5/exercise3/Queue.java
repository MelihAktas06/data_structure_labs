/**
 * Queue.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class Queue {
    private char[] data;
    private int front;
    private int rear;
    private int count;
    private int capacity;

    public Queue(int capacity) {
        this.capacity = capacity;
        this.data = new char[capacity];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    public void enqueue(char ch) {
        if (isFull()) {
            System.out.println("Queue is full!");
            return;
        }
        rear = (rear + 1) % capacity;
        data[rear] = ch;
        count++;
    }

    public char dequeue() {
        if (isEmpty()) {
            return '\0';
        }
        char item = data[front];
        front = (front + 1) % capacity;
        count--;
        return item;
    }

    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return data[front];
    }

    public int size() {
        return count;
    }
}
