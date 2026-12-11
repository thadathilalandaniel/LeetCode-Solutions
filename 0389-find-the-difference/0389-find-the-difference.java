/*class Solution {
    public char findTheDifference(String s, String t) {
        int i=0,j=0;
        while (i<s.length()||j<t.length()){
            if (s.charAt(i)==s.charAt(j));
            i++;j++;         
        }
        char res=t.charAt(j);
        return res;
    }
}*/
class Solution {
    public char findTheDifference(String s, String t) {
        char[] chs=s.toCharArray();
        char[] cht=t.toCharArray();
        int sums=0,sumt=0;
        for (char ch:chs)
            sums+=(int)ch;
        for (char ch:cht)
            sumt+=(int)ch;
        return (char)(sumt-sums);

    }
}
