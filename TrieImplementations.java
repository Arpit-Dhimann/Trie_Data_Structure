public class TrieImplementations {
    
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

    public static void main(String[] args) {
        // Dataset of words to populate the Trie
        String[] words = {"the", "a", "there", "their", "any"};
        
        // Insert each word into the Trie
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        // Test search
        System.out.println("🔍 TRIE SEARCH RESULTS:");
        System.out.println("thee\"  -> " + (search("thee") ? " Found" : " Not Found"));
        System.out.println("there\" -> " + (search("there") ? " Found" : " Not Found"));
        System.out.println("thor\"  -> " + (search("thor") ? " Found" : " Not Found"));
        System.out.println("an\"    -> " + (search("an") ? " Found" : " Not Found"));
    }
}