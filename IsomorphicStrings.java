class IsomorphicStrings {

    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Character> sToT = new HashMap<>();
        Set<Character> mappedTargets = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);

            if (sToT.containsKey(sChar)) {
                if (sToT.get(sChar) != tChar) {
                    return false;
                }
            } else {
                if (mappedTargets.contains(tChar)) {
                    return false;
                }
                sToT.put(sChar, tChar);
                mappedTargets.add(tChar);
            }
        }

        return true;
    }
}
