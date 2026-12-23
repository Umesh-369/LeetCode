class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n=candies.length;
        int max=0;
        for(int i=0;i<n;i++){
           max=Math.max(max,candies[i]);
        }
        List<Boolean> li=new ArrayList<>();
        for(int i=0;i<n;i++){
            int total=candies[i]+extraCandies;
            if(total>=max)li.add(true);
            else li.add(false);
        }
        return li;
    }
}