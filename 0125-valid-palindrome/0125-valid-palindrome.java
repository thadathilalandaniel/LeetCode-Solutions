/*class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length();
        String str=s;
        char[] ch=str.toCharArray();
        for(int i=0;i<n/2;i++){
            char temp=ch[n-i-1];
            ch[n-i-1]=ch[i];
            ch[i]=temp;
        }
        String res=new String(ch);
        if (res.equals(s))
            return true;
        return false;
    }
}*/
class Solution{
    public boolean isPalindrome(String s){
        if (s.isEmpty()){
            return true;
        }
        int start=0;
        int last=s.length()-1;
        while (start<=last){
            char currFirst=s.charAt(start);
            char currLast=s.charAt(last);
            if (!Character.isLetterOrDigit(currFirst)){
                start++;
            }else if(!Character.isLetterOrDigit(currLast)){
                last--;
            }else{
                if (Character.toLowerCase(currFirst)!=Character.toLowerCase(currLast)){
                    return false;
                }
                start++;
                last--;
            }
        }
        return true;
    }
}