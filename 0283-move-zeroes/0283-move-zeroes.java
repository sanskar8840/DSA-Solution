class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        int j=1;
        while(j<nums.length ){
            while(i<nums.length && nums[i]!=0){
                i++;
                j++;
            }
            while(j==0){
                j++;
            }
            if(j<nums.length && i<nums.length && nums[i]==0 && nums[j]!=0){
                nums[i]=nums[j];
                nums[j]=0;
                i++;
                j++;
            }
            
            else if(j<nums.length && nums[j]==0) j++;
            else if(i<nums.length && nums[i]!=0) i++;
        }
        
    }
}