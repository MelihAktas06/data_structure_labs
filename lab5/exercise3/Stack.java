/**
 * Stack.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class Stack {
    private char[] data;
    private int top;
    private int capacity;

    public Stack(int capacity) {
        this.capacity = capacity;
        this.data = new char[capacity];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public void push(char ch) {
        if (isFull()) {
            System.out.println("Stack is full!");
            return;
        }
        data[++top] = ch;
    }

    public char pop() {
        if (isEmpty()) {
            return '\0';
        }
        return data[top--];
    }

    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return data[top];
    }

    public int size() {
        return top + 1;
    }
}
