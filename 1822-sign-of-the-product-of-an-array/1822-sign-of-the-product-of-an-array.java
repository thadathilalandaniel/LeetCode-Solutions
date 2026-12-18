/* Brute Force doesnt work for some test cases
class Solution {
    public int arraySign(int[] nums) {
        int product=1;
        for (int i=0;i<nums.length;i++){
            product*=nums[i];
        }
        return signFunc(product);
    }
    int signFunc(int x){
    if (x>0)
        return 1;
    else if(x<0)
        return -1;
    return 0;
}
}
*/
class Solution {
    public int arraySign(int[] nums) {
        int nc=0,np=0;
        for (int i=0;i<nums.length;i++){
            if (nums[i]==0) return 0;
            if(nums[i]<0) nc++;
        }
        return signFunc(nc);
    }
    int signFunc(int x){
        if (x%2==0)
            return 1;
        else 
            return -1;
    }
}