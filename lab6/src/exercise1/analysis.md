# Exercise 1 Analysis

1. Current page after each operation:

| Operation | Current page |
| :--- | :--- |
| Initial state | null |
| Visit Google | google.com |
| Visit YouTube | youtube.com |
| Go back | google.com |
| Visit Facebook | Facebook.com |
| Go back | google.com |
| Go forward | Facebook.com |
| Visit StackOverflow | stackoverflow.com |

2. When a new page is visited, the forward stack is cleared because visiting a new page starts a new navigation path.

3. Stacks follow LIFO (Last In, First Out). The last page visited before going back is always the first one you return to, and the last page you backed out of is the first one you go forward to.

4. Time complexity:

| Method | Time Complexity | Explanation |
| :--- | :--- | :--- |
| push() | O(1) | Inserts a new node at top. |
| pop() | O(1) | Removes the top node and updates top. |
| peek() | O(1) | Just returns top.data without removing it. |
| visit() | O(n) (worst case) | Push and assignment are O(1), but clearing forwardStack pops all n items in it. |
| goBack() | O(1) | One push and one pop on linked stacks. |
| goForward() | O(1) | One push and one pop on linked stacks. |
