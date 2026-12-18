# Sorting Algorithms

A collection of sorting algorithms implemented in multiple programming languages, including **C**, **Java**, and **Algorithm Pseudocode (Algo)**.

This project aims to demonstrate how different sorting algorithms work through clear implementations, examples, and complexity analysis.

## Available Algorithms

| Algorithm | C | Java | Algo | Status |
|---|---|---|---|---|
| Selection Sort | ✓ | ✓ | ✓ | Completed |
| Bubble Sort | — | — | — | Planned |
| Insertion Sort | — | — | — | Planned |

## 1. Selection Sort

**Selection Sort** is a simple comparison-based sorting algorithm that repeatedly finds the smallest element in the unsorted portion of an array and places it in its correct position.

Also known as:
- Tri par sélection (French)
- Tri sélection
- Algorithme de tri par sélection
- Selection Sort Algorithm

### Implementations

- [C Implementation](selection-sort/c/selection_sort.c)
- [Java Implementation](selection-sort/java/Trie_Selection.java)
- [Algo Pseudocode Implementation](selection-sort/algo/selection_sort.algo)

### Example

**Input:**
```text
[3, -5, 10, 0, 1, -7]
```

**Output:**
```text
[-7, -5, 0, 1, 3, 10]
```

### Complexity Analysis

| Case | Time Complexity |
|---|---|
| Best Case | O(n²) |
| Average Case | O(n²) |
| Worst Case | O(n²) |

**Space Complexity:** O(1)

### How to Run (C)

Requirements: GCC compiler.

```bash
cd selection-sort/c
gcc -Wall -Wextra -std=c11 selection_sort.c -o selection_sort
./selection_sort
```

### How to Run (Java)

Requirements: JDK 21 or compatible Java compiler.

```bash
cd selection-sort/java
javac Trie_Selection.java
java Trie_Selection
```

### How to Run (Algo)

Requirements: Algo Compiler.

```bash
java -jar algo-compiler-1.6.0.jar selection-sort/algo/selection_sort.algo
```

## Project Structure

```text
sorting-algorithms/
│
├── README.md
├── .gitignore
│
└── selection-sort/
    ├── algo/
    │   └── selection_sort.algo
    │
    ├── c/
    │   └── selection_sort.c
    │
    └── java/
        └── Trie_Selection.java
```

## Technologies

- C
- Java
- Algorithm Pseudocode
- GCC
- JDK
- Git and GitHub

## Future Improvements

- [ ] Add Bubble Sort
- [ ] Add Insertion Sort
- [ ] Add more sorting algorithms
- [ ] Compare algorithm performance

## Author

**bdfennec**

GitHub: https://github.com/bdfennec

---

This project is continuously evolving as new sorting algorithms and language implementations are added.
