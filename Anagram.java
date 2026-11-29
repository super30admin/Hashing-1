// Time Complexity: O(n * k), where n is the number of strings and k is the max string length.
// Space Complexity: O(n * k) to store serialized frequency keys and grouped output lists.
// Each word is converted into a 26-letter frequency signature key and grouped into a hash map
// list of matching anagrams, with the map values returned as the grouped result.

class Anagram {

    private final Map<String, List<String>> groupedAnagrams;

    public Anagram() {
        this.groupedAnagrams = new HashMap<>();
    }

    private String buildFrequencyKey(String word) {
        int[] counts = new int[26];
        for (int i = 0; i < word.length(); i++) {
            counts[word.charAt(i) - 'a']++;
        }

        StringBuilder keyBuilder = new StringBuilder(26 * 3);
        for (int count : counts) {
            keyBuilder.append('#').append(count);
        }
        return keyBuilder.toString();
    }

    public List<List<String>> groupAnagrams(String[] inputArray) {
        groupedAnagrams.clear();

        if (inputArray == null || inputArray.length == 0) {
            return new ArrayList<>();
        }

        for (String word : inputArray) {
            String key = buildFrequencyKey(word);
            groupedAnagrams.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(groupedAnagrams.values());
    }
}
