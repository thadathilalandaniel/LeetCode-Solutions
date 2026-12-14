/*class Solution {
    public boolean repeatedSubstringPattern(String s) {
        /* Doubling the string and removing the first and last character and check it with the original string
        String doubled=s+s;
        String st=doubled.substring(1,doubled.length()-1);
        return st.contains(s);
    }
}*/
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0 && s.substring(0, i).repeat(n / i).equals(s)) {
                return true;
            }
        }
        return false;
    }
}