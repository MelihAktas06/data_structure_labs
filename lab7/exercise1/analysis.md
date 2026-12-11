# Exercise 1 Questions

1. If `queue2.enqueue(value)` were placed before the recursive call, the elements would be inserted in the same order they were dequeued from `queue1` (10 -> 20 -> 30 -> 40 -> 50), so the queue would just be copied instead of reversed.

2. Time complexity: O(n), because each of the n elements is dequeued once and enqueued once across n recursive calls.
