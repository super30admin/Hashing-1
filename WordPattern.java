import java.util.*;
/*
/*
Time complexity : 
Splitting the string takes O(m).
Iterating through the pattern and string array takes O(n)
iterations.

Space Complexity : O(m + n)
Two HashMaps take at most O(n) space 
The String array and extracted words take O(m) space.
*/

class WordPattern {
    public boolean wordPattern(String pattern, String s) {

        HashMap<Character, String> pattern1 = new HashMap<>(); 
        HashMap<String, Character> s1 = new HashMap<>();

        String[] sArray = s.split(" ");

        if(pattern.length()!=sArray.length){
            return false;
        }

        for(int i =0; i<pattern.length();i++){

            char c1 = pattern.charAt(i);
            String str = sArray[i];

            if(pattern1.containsKey(c1)){
                String val =pattern1.get(c1);
                if(!str.equals(val)){
                    return false;
                }
            }
            else{
                pattern1.put(c1,str);
            }

            if(s1.containsKey(str)){
                char val1 = s1.get(str);
                if(c1!=val1){
                    return false;
                }
            }
            else{
             s1.put(str,c1);
            }
        }
        return true;        
    }


    public static void main(String[] args){

        WordPattern obj = new WordPattern();
        String pattern = "abba";
        String s = "dog cat cat dog";


        System.out.println(obj.wordPattern(pattern,s));
    }
}