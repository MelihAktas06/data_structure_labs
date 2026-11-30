# Lab 6 Homework

## A. Operation complexity analysis

| Operation | Singly Linked List | Doubly Linked List | Stack | Queue |
| :--- | :--- | :--- | :--- | :--- |
| Insert at beginning | O(1) | O(1) | O(1) | N/A (not a standard queue op) |
| Insert at end | O(n) | O(1) | N/A | O(1) |
| Delete from beginning | O(1) | O(1) | O(1) | O(1) |
| Delete from end | O(n) | O(1) | N/A | N/A |
| Access the middle element | O(n) | O(n) | O(n) | O(n) |
| Search for a value | O(n) | O(n) | O(n) | O(n) |
| Peek at first/top element | O(1) | O(1) | O(1) | O(1) |

## B. Scenarios

**Scenario 1:**
- Stack (or Singly Linked List).
- Both insert at beginning and delete from beginning are O(1).

**Scenario 2:**
- Doubly Linked List.
- It supports both forward and backward traversal using next and prev pointers. Also deleting the last node takes O(1) using tail.prev, while in a singly linked list it takes O(n) because you have to traverse from head to find the node before the last one.

**Scenario 3:**
- Queue.
- Enqueue is O(1) and dequeue is O(1).
- A stack uses LIFO, so the most recent document would print first instead of the first one submitted.

## C. Sequence analysis (Singly Linked List, no tail)

1. Insert 5 at beginning: O(1)
2. Insert 60 at end: O(n)
3. Delete node containing 30: O(n)
4. Search for 40: O(n)
5. Delete the last node: O(n)
6. Access the middle element: O(n)

- **b.** Operations 2, 3, 4, 5, and 6 require traversing the list.
- **c.** Deleting the last node would drop from O(n) to O(1) because we can jump directly using tail and update tail = tail.prev.
- **d.** With 10,000 elements, all O(n) operations (insert at end, delete middle/last, search, access middle) become much slower compared to the O(1) insert at beginning.
