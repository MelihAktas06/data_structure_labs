/**
 * Bank.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 *
 * The Bank class manages three tellers and one waiting queue.
 * We will use a String array to represent the tellers:
 *  - tellers[0] represents Teller 1.
 *  - tellers[1] represents Teller 2.
 *  - tellers[2] represents Teller 3.
 *  - null means that the teller is available.
 */

public class Bank {
    private String[] tellers;
    private Queue waitingQueue;

    public Bank() {
        tellers = new String[3];
        waitingQueue = new Queue();
    }

    public Bank(int queueCapacity) {
        tellers = new String[3];
        waitingQueue = new Queue(queueCapacity);
    }

    public void customerArrives(String customerName) {
        for (int i = 0; i < tellers.length; i++) {
            if (tellers[i] == null) {
                tellers[i] = customerName;
                System.out.println(customerName + " is being served by Teller " + (i + 1) + ".");
                return;
            }
        }
        if (!waitingQueue.isFull()) {
            waitingQueue.enqueue(customerName);
            System.out.println("All tellers are busy. " + customerName + " added to the waiting queue.");
        } else {
            System.out.println("Waiting queue is full. " + customerName + " left the bank.");
        }
    }

    public void finishService(int tellerNumber) {
        int index = tellerNumber - 1;
        if (index < 0 || index >= tellers.length) {
            System.out.println("Invalid teller number.");
            return;
        }

        if (tellers[index] == null) {
            System.out.println("Teller " + tellerNumber + " is already available.");
            return;
        }

        System.out.println(tellers[index] + " finished service at Teller " + tellerNumber + ".");
        tellers[index] = null;

        if (!waitingQueue.isEmpty()) {
            String nextCustomer = waitingQueue.dequeue();
            tellers[index] = nextCustomer;
            System.out.println(nextCustomer + " is now being served by Teller " + tellerNumber + ".");
        }
    }

    public void displayStatus() {
        System.out.println("\n--- Bank Status ---");
        for (int i = 0; i < tellers.length; i++) {
            System.out.print("Teller " + (i + 1) + ": ");
            if (tellers[i] == null) {
                System.out.println("Available");
            } else {
                System.out.println(tellers[i]);
            }
        }

        System.out.print("Waiting Queue: ");
        waitingQueue.display();
        System.out.println("-------------------\n");
    }
}
