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

### 2. `WordBreak.java`
* **Description:** Solves the classic Word Break problem using Trie to determine if a string can be segmented into space-separated dictionary words.
* **Features Covered:**
  * **Segmentation Logic (`wordBreak`):** Recursively breaks down input strings using prefix lookups against the Trie.
  * **Dictionary Verification:** Validates complex multi-word matches efficiently.

### 3. `StartsWith.java`
* **Description:** Implements prefix searching to check if any stored word in the Trie begins with a given prefix string.
* **Features Covered:**
  * **Prefix Matching (`startsWith`):** Traverses the Trie nodes character-by-character to confirm structural presence without requiring complete word termination bounds.

### 4. `LongestWord.java`
* **Description:** Finds the longest string in the dictionary such that all of its prefixes are also present in the Trie.
* **Features Covered:**
  * **Prefix Chain Validation:** Recursively traverses valid nodes where `endOfWord` is true.
  * **Backtracking (`StringBuilder`):** Efficiently constructs and tracks candidate words to find the lexicographically best result.

### 5. `CountUniqueSubstrings.java`
* **Description:** Calculates the total number of unique substrings for any given string by building a suffix Trie.
* **Features Covered:**
  * **Suffix Insertion (`buildTrie`):** Inserts all possible suffixes of a string into the Trie structure.
  * **Node Counting (`countNodes`):** Counts total nodes in the Trie since each unique path/node directly maps to a unique substring.

---

## 🚀 How to Run

Make sure you have Java installed on your system. Compile and run any file using your terminal or command prompt:

```bash
# Example for TrieImplementations
javac TrieImplementations.java
java TrieImplementations

# Example for WordBreak
javac WordBreak.java
java WordBreak

# Example for StartsWith
javac StartsWith.java
java StartsWith

# Example for LongestWord
javac LongestWord.java
java LongestWord

# Example for CountUniqueSubstrings
javac CountUniqueSubstrings.java
java CountUniqueSubstrings
```

---
*Learning in public - Arpit Dhiman*