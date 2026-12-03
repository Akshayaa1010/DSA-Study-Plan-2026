class Solution {
    public int maxArea(int[] height) {
        int l=0,r=height.length-1,max=0;
        while(l<r){
            int w=r-l;
            int h=Math.min(height[l],height[r]);
            int a=w*h;
            max=Math.max(a,max);
            if(height[l]<height[r]){
                l++;
            }else{
                r--;
            }

            
        }
        return max;
        

        
    }
}