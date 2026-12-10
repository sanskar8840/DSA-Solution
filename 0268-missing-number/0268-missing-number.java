class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
        }
        if(sum==nums.length-1) return nums.length;
        int n=nums.length;
        return n*(n+1)/2-sum;
        
    }
}