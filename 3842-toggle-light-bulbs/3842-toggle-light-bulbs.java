class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> li=new HashSet<>();
        int n=bulbs.size();

        int[] freq=new int[101];
        for(int i=0;i<n;i++){
           freq[bulbs.get(i)]++;
        }

        for(int i=0;i<n;i++){
            if(freq[bulbs.get(i)]%2!=0)li.add(bulbs.get(i));
        }
        List<Integer> ans=new ArrayList<>();
        for(Integer ele:li){
            ans.add(ele);
        }
        
        Collections.sort(ans);
        return ans;
        
    }
}