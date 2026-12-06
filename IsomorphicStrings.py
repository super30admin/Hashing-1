class Solution:
    def isIsomorphic(self, s, t):
        # I check whether each character in s always maps to the same character in t.
        # I use two dictionaries to make sure the mapping works in both directions.
        # If I find a conflicting mapping, I return False; otherwise, I return True.

        s_to_t = {}
        t_to_s = {}

        for a, b in zip(s, t):
            if a in s_to_t and s_to_t[a] != b:
                return False

            if b in t_to_s and t_to_s[b] != a:
                return False

            s_to_t[a] = b
            t_to_s[b] = a

        return True