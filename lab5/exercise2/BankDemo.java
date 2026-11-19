/**
 * BankDemo.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

public class BankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank(5);

        bank.customerArrives("Ali");
        bank.customerArrives("Ayse");
        bank.customerArrives("Mehmet");
        bank.customerArrives("Zeynep");
        bank.customerArrives("Can");

        bank.displayStatus();

        bank.finishService(1);
        bank.finishService(2);

        bank.displayStatus();

        bank.finishService(1);
        bank.finishService(2);
        bank.finishService(3);

        bank.displayStatus();
    }
}
