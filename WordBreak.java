/* PROBLEM: Word Break Problem using Trie
            Given an input string and a dictionary of words, determine if 
            the input string can be segmented into a space-separated sequence 
            of one or more dictionary words.
*/

public class WordBreak {
    
    // Node structure for the Trie
    static class Node {
        Node[] children;
        boolean endOfWord;

        public Node() {
            // Initialize child array for 26 lowercase English alphabets (a-z)
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            // Marks whether the node represents the end of a complete word
            endOfWord = false;
        }
    }

    // Root node of the Trie (empty root)
    static Node root = new Node();

    // Method to insert a word into the Trie
    public static void insert(String word) {
        Node curr = root; // Start traversal from the root node
        
        for (int i = 0; i < word.length(); i++) {
            // Calculate index mapping (0 to 25) for character
            int idx = word.charAt(i) - 'a';

            // If the child node for current character does not exist, create a new Node
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            
            // If it's the last character of the word, set endOfWord to true
            if (i == word.length() - 1) {
                curr.children[idx].endOfWord = true;
            }
            
            // Move the pointer to the next child node
            curr = curr.children[idx];
        }
    }

    // Method to search for a key/word in the Trie (Time Complexity: O(L) where L is key length)
    public static boolean search(String key) {
        Node curr = root; // Start traversal from the root node
        
        for (int level = 0; level < key.length(); level++) {
            int idx = key.charAt(level) - 'a'; // Calculate index for current character
            
            // If the path breaks (character not found), the word does not exist
            if (curr.children[idx] == null) {
                return false;
            }
            
            // Move down to the next node
            curr = curr.children[idx];
        }
        
        // Return true only if we reached the end of the key AND it's marked as a complete word
        return curr.endOfWord == true;
    }

    // Method to check if a string can be broken into valid dictionary words
    public static boolean wordBreak(String key) {
        int len = key.length();

        if (len == 0) {
            return true;
        }

        for (int i = 1; i <= len; i++) {
            // Check if the prefix exists in Trie AND recursively check the remaining substring
            if (search(key.substring(0, i)) && wordBreak(key.substring(i))) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        // Sample dictionary words
        String[] words = { "i", "like", "sam", "samsung", "mobile", "ice" };
        
        // Insert each word into the Trie
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        // Test string for Word Break
        String key = "ilikesamsung";

        System.out.println("WORD BREAK TEST:");
        System.out.println("String \"" + key + "\" -> " + (wordBreak(key) ? " Can be segmented" : " Cannot be segmented"));
    }
}