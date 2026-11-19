/**
 * PalindromeDemo.java
 * Your Name:      Melih Aktas
 * Your Student ID: 240444029
 * Your Date:      16.11.2026
 */

import java.util.Scanner;

public class PalindromeDemo {
    public static boolean isPalindrome(String text) {
        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int len = cleaned.length();

        Stack stack = new Stack(len);
        Queue queue = new Queue(len);

        for (int i = 0; i < len; i++) {
            char ch = cleaned.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }

        while (!stack.isEmpty() && !queue.isEmpty()) {
            if (stack.pop() != queue.dequeue()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] testWords = {"madam", "racecar", "hello", "A man a plan a canal Panama", "level"};
        for (String word : testWords) {
            System.out.println("\"" + word + "\" -> " + (isPalindrome(word) ? "Palindrome" : "Not a Palindrome"));
        }

        System.out.print("\nEnter a word or phrase to check: ");
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            System.out.println("\"" + input + "\" -> " + (isPalindrome(input) ? "Palindrome" : "Not a Palindrome"));
        }
        scanner.close();
    }
}
