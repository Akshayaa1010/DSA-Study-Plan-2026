class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int l=0;
        for(int n:set){
            if(!set.contains(n-1)){
                int cur=n;
                int count=1;
                while(set.contains(cur+1)){
                    cur++;
                    count++;
                }
                 l=Math.max(l,count);


            }
           
        }
        return l;
        
    }
}