class Solution {
    public int[] plusOne(int[] digits) {
        /*If the last digit is less than 9 then just increment and return the array*/
        for (int i=digits.length-1;i>=0;i--){
            if (digits[i]<9){
                digits[i]++; /*This part handles the carry mechanism */
                return digits;}
            digits[i]=0;
        }
        /*making a new array with one size more than og array and making the first elemnt as 1  */
        int[] res=new int[digits.length+1];
        res[0]=1;
        return res;
    }
}