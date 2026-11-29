// Time Complexity: O(n + m), where n is the pattern length and m is the character length of str.
// Space Complexity: O(w) for the split words array, character-to-word map, and used-words set.
// After splitting str by spaces and checking equal length with pattern, each letter is matched
// one-to-one against its word via a map and set, returning false on mismatches or reuse.

class WordPattern {

    public boolean wordPattern(String pattern, String str) {
        String[] words = str.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> charToWord = new HashMap<>();
        Set<String> usedWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {
            char letter = pattern.charAt(i);
            String word = words[i];

            if (charToWord.containsKey(letter)) {
                if (!charToWord.get(letter).equals(word)) {
                    return false;
                }
            } else {
                if (usedWords.contains(word)) {
                    return false;
                }
                charToWord.put(letter, word);
                usedWords.add(word);
            }
        }

        return true;
    }
}
