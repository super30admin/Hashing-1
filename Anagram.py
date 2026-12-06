from collections import defaultdict

class Solution:
    def groupAnagrams(self, strs):
        # I use a dictionary to group words that have the same characters.
        # Sorting each word gives the same key for all its anagrams.
        # I add each word to its matching group and return all the groups.

        groups = defaultdict(list)

        for word in strs:
            key = ''.join(sorted(word))
            groups[key].append(word)

        return list(groups.values())