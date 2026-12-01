class Solution {
    public boolean searchMatrix(int[][] m, int t) {
        int r = m.length, c = m[0].length;
        int l = 0, h = r * c - 1;
        while (l <= h) {
            int mid = l + (h - l) / 2;
            int row=mid/c;
            int col=mid%c;
            if(m[row][col]==t){
                return true;
            }
            else if(m[row][col]<t){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
           

        }
        return false;
    }
}