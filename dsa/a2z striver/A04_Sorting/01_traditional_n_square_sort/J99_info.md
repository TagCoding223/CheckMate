# Bubble Sort
Your Bubble Sort implementation is **correct** and includes the important **early termination optimization**.

### What your code does well

```java
boolean notSwap = true;
```

You use a flag to detect whether any swap occurred during a pass.

```java
if (arr[j] > arr[j + 1]) {
    ...
    notSwap = false;
}
```

If a swap happens, the array was not fully sorted yet.

```java
if (notSwap) {
    break;
}
```

If an entire pass completes without any swap, the array is already sorted, so you stop early.

---

### Complexity

#### Best Case (already sorted)

```java
[1, 2, 3, 4, 5]
```

Only one pass runs.

**Time Complexity:** O(n)

#### Average Case

**Time Complexity:** O(n²)

#### Worst Case (reverse sorted)

```java
[5, 4, 3, 2, 1]
```

**Time Complexity:** O(n²)

#### Space Complexity

**O(1)** (in-place sorting)

---

### Minor Improvement

Your outer loop:

```java
for (int i = 0; i < n; i++)
```

can be:

```java
for (int i = 0; i < n - 1; i++)
```

because after `n - 1` passes the array must be sorted.

Revised version:

```java
public static void bubbleSort(int[] arr) {
    int n = arr.length;

    for (int i = 0; i < n - 1; i++) {
        boolean notSwap = true;

        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;

                notSwap = false;
            }
        }

        if (notSwap) {
            break;
        }
    }
}
```

---

### Interview Feedback

If you write this in an interview and explain:

* Why `j < n - i - 1`
* Why the `notSwap` flag reduces best-case complexity to O(n)
* That Bubble Sort is **stable** and **in-place**

then this would generally be considered a strong Bubble Sort implementation.

---

# Selection Sort

Yes, your Selection Sort implementation is **correct**.

### How it works

For each position `i`:

1. Assume the current element is the minimum:

   ```java
   int minIdx = i;
   ```

2. Search the remaining unsorted portion:

   ```java
   for (int j = i + 1; j < n; j++)
   ```

3. Update `minIdx` when a smaller element is found:

   ```java
   if (arr[minIdx] > arr[j]) {
       minIdx = j;
   }
   ```

4. Swap only if a smaller element was found:

   ```java
   if (minIdx != i)
   ```

This extra condition avoids unnecessary self-swaps, which is a nice optimization.

---

### Example

Input:

```java
[64, 25, 12, 22, 11]
```

Pass 1:

* Minimum = `11` (index 4)
* Swap with index 0

```java
[11, 25, 12, 22, 64]
```

Pass 2:

* Minimum = `12`
* Swap with index 1

```java
[11, 12, 25, 22, 64]
```

And so on...

---

### Complexity

| Case    | Time  |
| ------- | ----- |
| Best    | O(n²) |
| Average | O(n²) |
| Worst   | O(n²) |

Selection Sort always scans the remaining array, even if already sorted.

Space Complexity:

```text
O(1)
```

---

### Interview Notes

A few important points interviewers may ask:

#### Number of Comparisons

Always:

[
\frac{n(n-1)}{2}
]

comparisons ⇒ O(n²)

#### Number of Swaps

At most:

```text
n - 1
```

swaps

This is an advantage over Bubble Sort, which can perform many more swaps.

#### Stability

Standard Selection Sort (including your version) is **not stable**.

Example:

```java
[(5,A), (5,B), (3,C)]
```

After selecting `3` and swapping:

```java
[(3,C), (5,B), (5,A)]
```

The relative order of equal keys (`5,A` and `5,B`) changed.

---

### Verdict

Your implementation is:

* ✅ Correct
* ✅ In-place (`O(1)` extra space)
* ✅ Avoids unnecessary swaps
* ❌ Not stable (same as standard Selection Sort)

This is a clean interview-ready Selection Sort implementation.

---

# Insertion Sort

Yes, your Insertion Sort implementation is **correct**.

### Walkthrough

```java
for (int i = 1; i < n; i++) {
```

Starts from the second element because a single element is already considered sorted.

```java
int currInsertVal = arr[i];
int j = i - 1;
```

Store the element to insert and start checking from the sorted portion's last index.

```java
while (j >= 0) {
    if (arr[j] > currInsertVal) {
        arr[j + 1] = arr[j];
    } else {
        break;
    }
    j--;
}
```

Shift all larger elements one position to the right.

```java
arr[j + 1] = currInsertVal;
```

Insert the element into its correct position.

---

### Example

Input:

```java
[5, 3, 4]
```

#### Pass 1 (`i = 1`)

```java
currInsertVal = 3
```

Shift `5` right:

```java
[5, 5, 4]
```

Insert `3`:

```java
[3, 5, 4]
```

#### Pass 2 (`i = 2`)

```java
currInsertVal = 4
```

Shift `5` right:

```java
[3, 5, 5]
```

Insert `4`:

```java
[3, 4, 5]
```

---

### Small Improvement

The `while` condition can absorb the comparison:

```java
while (j >= 0 && arr[j] > currInsertVal) {
    arr[j + 1] = arr[j];
    j--;
}
```

Then:

```java
arr[j + 1] = currInsertVal;
```

Complete version:

```java
public static void insertionSort(int[] arr) {
    int n = arr.length;

    for (int i = 1; i < n; i++) {
        int currInsertVal = arr[i];
        int j = i - 1;

        while (j >= 0 && arr[j] > currInsertVal) {
            arr[j + 1] = arr[j];
            j--;
        }

        arr[j + 1] = currInsertVal;
    }
}
```

This is functionally equivalent to your code but is the form most commonly seen in textbooks and interviews.

---

### Interview Notes

#### Time Complexity

| Case                   | Complexity |
| ---------------------- | ---------- |
| Best (already sorted)  | O(n)       |
| Average                | O(n²)      |
| Worst (reverse sorted) | O(n²)      |

#### Space Complexity

```text
O(1)
```

#### Stability

Insertion Sort is **stable** because equal elements are not moved past each other.

In your code:

```java
if (arr[j] > currInsertVal)
```

(not `>=`)

So equal values keep their relative order.

---

### Verdict

Your implementation is:

* ✅ Correct
* ✅ In-place
* ✅ Stable
* ✅ Interview-ready
* ✅ Best-case O(n)

No logical errors found.
