/* PROBLEM: Count Unique Substrings of a String using Trie
            Given a string, find the total number of unique substrings 
            it has by inserting all its suffixes into a Trie and counting the nodes.
*/

public class CountUniqueSubstrings {
    
    // Node structure for the Trie
    static class Node {
        Node[] children;
        boolean endOfWord;

        public Node() {
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            endOfWord = false;
        }
    }

    // Root node of the Trie
    static Node root = new Node();

    // Method to insert a word into the Trie
    public static void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            if (i == word.length() - 1) {
                curr.children[idx].endOfWord = true;
            }
            curr = curr.children[idx];
        }
    }

    // Method to build Trie with all suffixes of the string
    public static void buildTrie(String str) {
        root = new Node();
        for (int i = 0; i < str.length(); i++) {
            insert(str.substring(i));
        }
    }

    // Method to count total nodes in the Trie (each node represents a unique prefix/substring)
    public static int countNodes(Node root) {
        if (root == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null) {
                count += countNodes(root.children[i]);
            }
        }
        return 1 + count; // extra one for the current node
    }

    public static void main(String[] args) {
        String str = "ababa"; // Example string

        // Build Trie using all suffixes of the string
        buildTrie(str);

        // Total unique substrings equal total nodes in the Trie
        int uniqueSubstrings = countNodes(root);

        System.out.println("COUNT UNIQUE SUBSTRINGS TEST:");
        System.out.println("String \"" + str + "\" -> Total Unique Substrings: " + uniqueSubstrings);
    }
}