/**
 * QueueDemo.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> studentQueue = new Queue<>(10);

        String[] students = {
            "Ali", "Ayse", "Mehmet", "Zeynep", "Can",
            "Elif", "Burak", "Selin", "Emre", "Deniz"
        };
        for (String name : students) {
            studentQueue.enqueue(name);
        }

        System.out.print("Original Queue: ");
        studentQueue.display();

        System.out.println("Queue Size: " + studentQueue.size());

        System.out.println("First Student (peek): " + studentQueue.peek());

        System.out.println("Removed: " + studentQueue.dequeue());
        System.out.println("Removed: " + studentQueue.dequeue());
        System.out.println("Removed: " + studentQueue.dequeue());

        System.out.print("Remaining Queue: ");
        studentQueue.display();

        System.out.println("Final Queue Size: " + studentQueue.size());
    }
}
