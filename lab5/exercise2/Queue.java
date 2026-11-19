/**
 * Queue.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class Queue {
    private Node front;
    private Node rear;
    private int size;
    private int capacity;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
        this.capacity = Integer.MAX_VALUE;
    }

    public Queue(int capacity) {
        this.front = null;
        this.rear = null;
        this.size = 0;
        this.capacity = capacity;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public boolean isFull() {
        return size >= capacity;
    }

    public int size() {
        return size;
    }

    public void enqueue(String data) {
        if (isFull()) {
            return;
        }
        Node newNode = new Node(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String removedData = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return removedData;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
