/* PROBLEM: Longest Word with All Prefixes using Trie
            Find the longest string in the dictionary such that all of its 
            prefixes are also present in the dictionary.
*/

public class LongestWord {
    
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
    static String ans = "";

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

    // Method to find the longest word with all its prefixes existing in the Trie
    public static void longestWord(Node root, StringBuilder curr) {
        for (int i = 0; i < 26; i++) {
            // Check if child exists AND it represents a complete word (all prefixes condition)
            if (root.children[i] != null && root.children[i].endOfWord == true) {
                curr.append((char) (i + 'a'));
                
                if (curr.length() > ans.length()) {
                    ans = curr.toString();
                }
                
                longestWord(root.children[i], curr);
                curr.deleteCharAt(curr.length() - 1); // Backtrack
            }
        }
    }

    public static void main(String[] args) {
        // Sample dictionary words
        String[] words = { "a", "banana", "app", "appl", "ap", "apply", "apple" };
        
        // Insert each word into the Trie
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        // Find the longest word
        longestWord(root, new StringBuilder(""));

        System.out.println("LONGEST WORD WITH ALL PREFIXES:");
        System.out.println("Longest Word -> " + ans);
    }
}