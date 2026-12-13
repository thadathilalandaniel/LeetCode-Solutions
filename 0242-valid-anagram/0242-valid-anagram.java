/*class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length())
            return false;
        int[] freq=new int[26];
        /* there are 0-25 index positions the first increments the the count of each letter at each index postion by one and the next line decrements it by one therefor at the end it becomes zero making it a anagram
        for (int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        for (int c:freq){
           if(c!=0)
             return false;
        }
        return true;
    }
}*/

class Solution
{
    public boolean isAnagram(String s, String t)
    {
        char newS[]=s.toCharArray();
        char newT[]=t.toCharArray();
        Arrays.sort(newS);
        Arrays.sort(newT);
        return Arrays.equals(newS, newT);
    }
}