class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length/2;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }else{
                int freq=map.get(nums[i])+1;
                if(freq>n) return nums[i];
                else{
                    map.put(nums[i],freq);
                }
            }
        }
        return nums[0];
        
    }
}