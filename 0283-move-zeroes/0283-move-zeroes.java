/*Brute Force which completely fails
class Solution {
    public void moveZeroes(int[] nums) {
        int[] n1=new int[nums.length];
        int[] zero=new int[nums.length];
        int a=0,b=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                n1[a++]=nums[i];
            }
            else 
                zero[b++]=nums[i];
        }
        System.arraycopy(n1,0,nums,0,a);
        System.arraycopy(zero,0,nums,a,b);

    }
}*/
class Solution {
     public void moveZeroes(int[] nums) {
        int size=0;
        for (int i=0;i<nums.length;i++){
            if(nums[i]==0)
                size++;
            else{
                if(size>0){
                    int t=nums[i];
                    nums[i]=0;
                    nums[i-size]=t;
                }
            }
        }
    }
}