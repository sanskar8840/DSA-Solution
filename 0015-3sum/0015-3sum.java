class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
       // List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int l = i + 1;
            int r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0 ) {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[l]);
                    list.add(nums[r]);
                    ans.add(list);

                while(l<nums.length-1 && nums[l]==nums[l+1]){
                    l++;
                }
                while(r>0 && nums[r]==nums[r-1]){
                    r--;
                }
                                    l++;
                    r--;
                }

                 else if (sum > 0) {
                    r--;
                } else {
                    l++;
                }
            }
        }
        return ans;

    }
}