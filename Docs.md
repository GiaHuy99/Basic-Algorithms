Exercise_1: Find K is largest/shortest number in the list
# PriorityQueue (Java) - Quick Notes

`PriorityQueue` is a **priority-based data structure**, **not** a fully sorted collection.

In Java, `PriorityQueue` is implemented using a **Binary Heap**, and the heap is stored internally as an **array** for efficient memory usage and performance.

## Key Characteristics

* Only the **highest-priority element** is guaranteed to be at the **root** (accessible using `peek()`).
* The remaining elements are **not sorted** like they would be with `Arrays.sort()`.

## Default Behavior

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
```

This creates a **Min Heap**.

* `peek()` returns the **smallest** element.
* `poll()` removes and returns the **smallest** element.

## Max Heap

```java
PriorityQueue<Integer> pq =
        new PriorityQueue<>(Collections.reverseOrder());
```

This creates a **Max Heap**.

* `peek()` returns the **largest** element.
* `poll()` removes and returns the **largest** element.

## Heap Property

After every call to `offer()` or `poll()`, the heap automatically performs **heapify** to maintain the heap property, ensuring that the highest-priority element is always at the root.

## Time Complexity

| Operation | Time Complexity |
| --------- | --------------- |
| `offer()` | `O(log n)`      |
| `poll()`  | `O(log n)`      |
| `peek()`  | `O(1)`          |

## Core Idea

> **A PriorityQueue is not designed to sort all elements. It is designed to efficiently retrieve the highest-priority element (smallest in a Min Heap or largest in a Max Heap).**

## Common Interview Problems

* Kth Largest Element
* Kth Smallest Element
* Top K Frequent Elements
* Merge K Sorted Lists
* Merge K Sorted Arrays
* Dijkstra's Shortest Path
* Meeting Rooms II
* Find Median from Data Stream

## Remember

* **Heap** is the logical data structure.
* **Array** is the physical storage used by Java's implementation.
* `PriorityQueue` always maintains the heap property automatically after insertion or removal.
* Never assume the internal elements are fully sorted—only the root is guaranteed to be the highest-priority element.
 

===============================
Exercise_2:Merge K Sorted Lists
# Merge K Sorted Arrays - Quick Notes

## Problem

Given `k` sorted arrays, merge them into one sorted array.

Example:

```text
[
    [1,4,7],
    [2,5,8],
    [3,6,9]
]

Output:
[1,2,3,4,5,6,7,8,9]
```

---

# Core Idea

The arrays are **already sorted**, so we never need to compare every element.

At any moment, the smallest possible number can only be the **current element** of each array.

Therefore:

> **The heap always stores exactly one current candidate from each array.**

---

# What does the Heap store?

The heap does **not** store an `Integer`.

It stores a `Node`.

```java
class Node {
    int value;          // value used for comparison
    int arrayIndex;     // which array this value belongs to
    int elementIndex;   // index inside that array
}
```

Example:

```text
(value=5, arrayIndex=1, elementIndex=1)

means

Array 1

2 5 8
  ^
```

---

# Why store arrayIndex and elementIndex?

Suppose we only store:

```text
5
```

After polling `5`, we don't know:

* Which array did it come from?
* What is the next element?

By storing:

```text
(value=5, arrayIndex=1, elementIndex=1)
```

we immediately know the next element is:

```java
arrays[arrayIndex][elementIndex + 1]
```

which is

```text
8
```

---

# Initialization (Run Only Once)

```java
for (each array) {
    offer(first element of that array);
}
```

Example:

```text
Array 0
1 4 7

Array 1
2 5 8

Array 2
3 6 9
```

Heap initially contains:

```text
(1,0,0)

(2,1,0)

(3,2,0)
```

Only the **first element** of each array is inserted because every array is already sorted.

---

# Processing

Repeat until the heap becomes empty.

## Step 1

```text
poll()
```

Take the smallest `Node`.

Example:

```text
(1,0,0)
```

---

## Step 2

Append its value to the result.

```text
Result

[1]
```

---

## Step 3

Find the next element in the **same array**.

Current node:

```text
(value=1, arrayIndex=0, elementIndex=0)
```

Next element:

```text
Array 0

1 4 7
  ^
```

Offer:

```text
(4,0,1)
```

back into the heap.

Repeat until the heap is empty.

---

# Visualization

Initial

```text
Array 0
1 → 4 → 7
^

Array 1
2 → 5 → 8
^

Array 2
3 → 6 → 9
^

Heap

1
2
3
```

Poll

```text
1
```

↓

Result

```text
[1]
```

↓

Offer

```text
4
```

↓

Heap

```text
2
3
4
```

Continue

```text
Poll 2

↓

Result [1,2]

↓

Offer 5

↓

Heap

3
4
5
```

Continue until every array is exhausted.

---

# Important Concept

The heap **does not** contain all elements.

It only contains:

> **One current candidate from each array.**

If there are:

* 3 arrays → Heap contains at most **3 Nodes**.
* 10 arrays → Heap contains at most **10 Nodes**.
* 100 arrays → Heap contains at most **100 Nodes**.

This limit is imposed by the **algorithm**, not by `PriorityQueue`.

---

# PriorityQueue Comparator

```java
PriorityQueue<Node> heap =
    new PriorityQueue<>(
        (a, b) -> Integer.compare(a.value, b.value)
    );
```

Meaning:

> Compare two `Node` objects by their `value`.

The heap always keeps the **smallest value** at the root (Min Heap).

---

# Algorithm

```text
Create an empty Min Heap.

↓

Insert the first element of every array.

↓

While the heap is not empty

    poll()

    add value to result

    if the same array has another element

        offer(next element)

↓

Return result.
```

---

# Time Complexity

Let:

* `k` = number of arrays
* `N` = total number of elements

Each `offer()` and `poll()` takes:

```text
O(log k)
```

Since every element is processed exactly once:

```text
Time Complexity: O(N log k)

Space Complexity: O(k)
```

---

# Key Takeaways

* `PriorityQueue` stores **Node**, not just integers.
* The comparator decides **how Nodes are ordered**.
* `value` is used for comparison.
* `arrayIndex` and `elementIndex` tell us where to find the next element.
* The heap is only a **working data structure**.
* The final answer is stored in the **result array/list**.
* Each array contributes **at most one Node** to the heap at any given time.
* The initialization `for` loop runs **only once**; afterwards, the `while` loop controls the entire merge process.
