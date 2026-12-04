class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        
        int count=0;
        int prefix=0;
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            int key=prefix-goal;
            if(map.containsKey(key)){
                count+=map.get(key);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
      return count;
    }
}