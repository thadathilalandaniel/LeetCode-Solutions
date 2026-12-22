/*class Solution {
    public boolean isMonotonic(int[] nums) {
        int flag=0;
        for (int i=0;i<nums.length;i++){
            for (int j=i+1;j<=nums.length;j++){
                if (i<=j && (nums[i]<=nums[j]||nums[i]>=nums[j])){
                    flag=0
                }
            }
        }
        return false;
    }
}*/
class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean inc=true, dec=true;
        for (int i=1;i<nums.length;i++){
            if (nums[i]<nums[i-1])
                inc=false;
            if (nums[i]>nums[i-1])
                dec=false;
        }
        return inc||dec;
    }
}