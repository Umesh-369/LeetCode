class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0)nums[i]=-1;
        }

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int max_len=0;
        
        int prefix=0;
        for(int i=0;i<n;i++){
           prefix+=nums[i];
           int key=prefix;
           if(map.containsKey(key)){
            max_len=Math.max(max_len,i-map.get(key));
           }
           else{

           map.put(prefix,i);
           }
           
        }

        return max_len;
    }
}