class Solution {
    public String reverseWords(String s) {
        char[]arr=s.toCharArray();
        int l=0;
        for(int i=0;i<=arr.length;i++){
        if(i==arr.length||arr[i]==' '){
            int r=i-1;
            while(l<r){
                char t=arr[l];
                arr[l]=arr[r];
                arr[r]=t;
                l++;
                r--;
            }
            l=i+1;

        }
        }
        return new String(arr);
        
    }
}