# Task 2 Analysis

**1. What is the exact cause of ConcurrentModificationException in Java?**
The `ConcurrentModificationException` occurs when a collection (like an `ArrayList`) is structurally modified (i.e., elements are added or removed) while an iterator is concurrently iterating over it, without using the iterator's own modification methods. The iterator maintains an `expectedModCount` which it compares against the collection's actual `modCount`. If they do not match during a `.next()` or `.hasNext()` call, it immediately throws this exception to fail-fast and prevent unpredictable behavior.

**2. What code pattern at line 142 most likely triggered this error?**
The code at line 142 is most likely iterating over a list of transactions using an enhanced `for` loop (which uses an Iterator under the hood) and attempting to directly remove an element from the underlying list inside the loop. 
Example of the problematic pattern:
```java
for (Transaction t : transactions) {
    if (t.isInvalid()) {
        transactions.remove(t); // Modifying the list directly during iteration triggers CME
    }
}
```

**3. Provide the minimal code change (one or two lines) that resolves this safely.**
The most robust and minimal fix in Java 8+ is to use the `removeIf` method on the collection, which safely handles the iteration and conditional removal internally:
```java
// Minimal fix:
transactions.removeIf(t -> t.isInvalid());
```
*(Alternatively, if using an explicit iterator block: `if (iterator.next().isInvalid()) iterator.remove();`)*
