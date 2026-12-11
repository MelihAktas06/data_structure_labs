# Exercise 2 Part D - Time Complexity

| Data structure / Algorithm | Operation | Best Case | Worst Case |
| :--- | :--- | :--- | :--- |
| Queue | Enqueue (with rear) | O(1) | O(1) |
| Queue | Dequeue | O(1) | O(1) |
| Doubly Linked List | Insert at end (with tail) | O(1) | O(1) |
| Doubly Linked List | Search by ID | O(1) | O(n) |
| Doubly Linked List | Delete by ID | O(1) | O(n) |
| Selection Sort | sorting | O(n²) | O(n²) |
| Insertion Sort | sorting | O(n) | O(n²) |

**Why do the sorting algorithms have different complexities?**

- **Selection Sort:** O(n²) in all cases, because it always scans the remaining unsorted part of the list to find the minimum element even if the list is already sorted.
- **Insertion Sort:** Best case is O(n), because when the list is already sorted each element only needs one comparison with the previous node and no shifts/swaps happen.
