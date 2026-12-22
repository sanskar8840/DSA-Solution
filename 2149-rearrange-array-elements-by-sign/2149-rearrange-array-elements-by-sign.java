class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                list1.add(nums[i]);

            } 
            else{
                list2.add(nums[i]);
            }
        }
        int k=0;
        for(int j=0;j<nums.length-1;j=j+2){
            nums[j]=list1.get(k);
            nums[j+1]=list2.get(k);
            k++;


        }
        return nums;

        
    }
}