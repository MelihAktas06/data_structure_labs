/**
 * Queue.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class Queue<T> {
    private T[] data;
    private int front;
    private int rear;
    private int count;
    private int capacity;

    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        this.capacity = capacity;
        this.data = (T[]) new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public void enqueue(T item) {
        if (isFull()) {
            System.out.println("Queue is full!");
            return;
        }
        rear = (rear + 1) % capacity;
        data[rear] = item;
        count++;
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }
        T removedItem = data[front];
        data[front] = null;
        front = (front + 1) % capacity;
        count--;
        return removedItem;
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return data[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    public int size() {
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.print(data[index]);
            if (i < count - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
