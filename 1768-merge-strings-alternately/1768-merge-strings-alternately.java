/*Absolute DogShit*/
/*class Solution {
    public String mergeAlternately(String word1, String word2) {
        String result="";
        int len=0;
        if (word1.length()>word2.length())
            len+=word1.length();
        else
            len+=word2.length();
        
        for (int i=0; i<len;i++){
            result+=word1.charAt(i);
            result+=word2.charAt(i);
        }
        return result;
    }
}*/

class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res=new StringBuilder();
        int i=0;
        while (i<word1.length()||i<word2.length()){
            if (i<word1.length())
                res.append(word1.charAt(i));
            if (i<word2.length())
                res.append(word2.charAt(i));
            i++;
        }
        return res.toString();
    }
}