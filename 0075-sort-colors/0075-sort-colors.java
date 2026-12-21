class Solution {
    public void sortColors(int[] nums) {
        int curr = 0;
        int left = 0;
        int right = nums.length - 1;
        while (curr <= right) {
            if (nums[curr] == 2) {
                int temp = nums[right];
                nums[right] =2;
                nums[curr] = temp;
                right--;
            } else if (nums[curr] == 1) {
                curr++;
            } else {
                int temp1 = nums[curr];
                nums[curr] = nums[left];
                nums[left] = temp1;

                if(nums[left]==0 && nums[curr]==0) {
                    curr++;
                    left++;
                }
                else{
                    left++;
                }
            }
        }

    }
}