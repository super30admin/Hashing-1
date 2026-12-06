class Solution:
    def wordPattern(self, pattern, s):
        # I split the string into words and check if the number of words matches the pattern.
        # I use two dictionaries to keep track of the letter-to-word and word-to-letter mappings.
        # If a letter or word maps to something different, I return False; otherwise, I return True.

        words = s.split()

        if len(pattern) != len(words):
            return False

        char_to_word = {}
        word_to_char = {}

        for char, word in zip(pattern, words):
            if char in char_to_word and char_to_word[char] != word:
                return False

            if word in word_to_char and word_to_char[word] != char:
                return False

            char_to_word[char] = word
            word_to_char[word] = char

        return True