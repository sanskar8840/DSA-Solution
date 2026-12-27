class Solution {

    int findTwoElement(int arr[]) {
        // code here
        ArrayList<Integer> list =new ArrayList<>();
        int [] nums=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            nums[arr[i]]=nums[arr[i]]+1;
        }
        int[] ans=new int[2];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>=2) ans[0]=i;
            if(nums[i]==0) ans[1]=i;
        }
        list.add(ans[0]);
        list.add(ans[1]);
        return list.get(0);
    }


    public int findDuplicate(int[] nums) {
        return findTwoElement(nums);

        
    }
}