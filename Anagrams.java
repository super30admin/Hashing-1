import java.util.*;
/*
Time Complexity: O(n * m log m)
Where n is the number of strings in the input array
and m is the maximum length of a string.
Iterating through all strings takes O(n).
Converting each string into a character array takes O(m).
Sorting each character array takes O(m log m).
Converting the sorted character array back into a string
takes O(m).

Since we are sorting each string inside the loop,
the total time complexity is O(n * m log m).

Space Complexity: O(n * m)
In the worst case, the HashMap stores n unique sorted
strings as keys, each of maximum length m.
The lists store O(n) references to the original strings.
The temporary character array takes O(m) space.

Approach:
1. Iterate through each string in the input array.
2. Convert the string into a character array and sort it.
3. Convert the sorted character array back into a string.
4. Use the sorted string as the key in the HashMap.
5. If the key does not exist, create a new ArrayList.
6. Add the original string to its corresponding list.
7. Return all the values from the HashMap as an ArrayList.
*/



class Anagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        
        for(int i =0; i<strs.length;i++){
            
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            String  sortedStr = new String(c);

            if(!map.containsKey(sortedStr)){
                map.put(sortedStr, new ArrayList<>());
            }
            map.get(sortedStr).add(strs[i]);

        }
        return new ArrayList<>(map.values());

    }

    public static void main(String[] args){

        Anagrams obj = new Anagrams();
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(obj.groupAnagrams(strs));
    }
}