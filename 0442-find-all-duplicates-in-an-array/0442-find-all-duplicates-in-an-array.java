class Solution {
    public List<Integer> findDuplicates(int[] arr) {
      HashMap<Integer,Integer> mp=new HashMap<>();
      List<Integer> list=new ArrayList<>();
        
        for(int i=0;i<arr.length;i++){
            if(mp.containsKey(arr[i])){
                int f=mp.get(arr[i])+1;
                mp.put(arr[i],f);
            }else{
                mp.put(arr[i],1);
                
            }
        }
        for(Map.Entry<Integer,Integer> e: mp.entrySet()){
            if(e.getValue()>1) list.add(e.getKey());
        }
       Collections.sort(list);
       return list;
        
    }
}