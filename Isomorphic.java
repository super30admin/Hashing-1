
/*
Time Complexity : Iterating through 2 strings take O(m) + O(n) ->As both lengths are equal -->O(n)
Space Complexity : for  2 arrays - O(256) + O(256) = O(1)

Appraoch:
1.Iterate through string s  and get the value or index where its correspoing mapping from t should be stored in the array and then store it. Simmilary from T to s.
If the element that is already mapped is not same when it encounters again then those are not isomorphic.Then return false;
*/

class Isomorphic {

    public boolean isIsomorphic(String s, String t) {

        char[] sarray = new char[256];
        char[] tarray = new char[256];

        int l = s.length();

        for(int i=0;i<l;i++){

           char sChar = s.charAt(i);
            char tChar = t.charAt(i);

            int index1 = sChar - ' '; // Instead of a - we are using space becoz there can be upper case letters also//
            if(sarray[index1] == 0){
            sarray[index1] = tChar;
            }
            else{
                char ele = sarray[index1];
                if(tChar!= ele){
                    return false;
                }
            }

            int index2 = tChar - ' ';
            if(tarray[index2] == 0){
            tarray[index2] = sChar;
            }
            else{
                char ele1 = tarray[index2];
                if(sChar!= ele1){
                    return false;
                }
            }
        }
        return true; 
    }

    public static void main(String[] args){

        Isomorphic obj = new Isomorphic();
        String s = "f11";
        String t = "b23";
        System.err.println(obj.isIsomorphic(s,t));
    }
}