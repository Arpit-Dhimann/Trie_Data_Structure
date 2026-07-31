# Trie Data Structure Repository

This repository contains Java implementations and core operational logic for the **Trie (Prefix Tree)** data structure.

---

## 📁 Files Included

### 1. `TrieImplementations.java`
* **Description:** Implements a standard Trie from scratch, featuring node structures, word insertion, and prefix/word search capabilities.
* **Features Covered:**
  * **Node Structure:** Custom `Node` class maintaining an array of 26 children (`Node[] children`) for lowercase English alphabets (`a-z`) and an `endOfWord` flag.
  * **Insertion (`insert`):** Efficiently inserts words character-by-character into the prefix tree with $O(L)$ time complexity (where $L$ is the length of the word).
  * **Search (`search`):** Validates if a complete word exists in the Trie by tracking character paths and verifying the `endOfWord` boundary.
  * **Formatted Test Suite:** Includes structured validation checks with clean terminal outputs for sample queries.

---

## 🚀 How to Run

Make sure you have Java installed on your system. Compile and run the file using your terminal or command prompt:

```bash
# Compile
javac TrieImplementations.java

# Run
java TrieImplementations
```

---
*Learning in public - Arpit Dhiman*