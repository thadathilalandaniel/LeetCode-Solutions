class Solution {
    public boolean repeatedSubstringPattern(String s) {
        /* Doubling the string and removing the first and last character and check it with the original string*/
        String doubled=s+s;
        String st=doubled.substring(1,doubled.length()-1);
        return st.contains(s);
    }
}