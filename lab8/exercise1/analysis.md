# Exercise 1 Questions

| Operation | Time Complexity |
| :--- | :--- |
| Merge Sort | O(n log n) |
| Examining consecutive groups | O(n) |

- **Why is Merge Sort O(n log n)?**  
  Merge Sort divides the array in half at each step (log n levels) and merges all n elements at each level, giving O(n log n) total time.

- **Why is examining the groups O(n)?**  
  The loop runs from `i = 0` to `n - m` once, doing a constant-time subtraction and comparison in each step, which is O(n - m + 1) = O(n).
