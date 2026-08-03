/* PROBLEM: StartsWith Problem using Trie
            Given a dictionary of words and a prefix string, determine if 
            any word in the Trie starts with the given prefix.
*/

public class StartsWith {
    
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

    // Method to check if any word in the Trie starts with the given prefix
    public static boolean startsWith(String prefix) {
        Node curr = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        // Sample dictionary words
        String[] words = { "apple", "app", "mango", "man", "woman" };
        
        // Insert each word into the Trie
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        // Test prefixes
        String prefix1 = "app";
        String prefix2 = "moon";

        System.out.println("STARTS WITH TEST:");
        System.out.println("Prefix \"" + prefix1 + "\" -> " + (startsWith(prefix1) ? " Exists" : " Does not exist"));
        System.out.println("Prefix \"" + prefix2 + "\" -> " + (startsWith(prefix2) ? " Exists" : " Does not exist"));
    }
}