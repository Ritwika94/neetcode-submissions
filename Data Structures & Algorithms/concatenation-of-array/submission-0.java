class Solution {
    public int[] getConcatenation(int[] nums) {
       int l=0;
       int n=nums.length;
       int ans[]=new int[2*n] ;
       for(int i =0;i<n;i++){
            ans[i]=nums[i];
       }
       int j=n;
       while(j<2*n && l<n){
        ans[j]=nums[l];
        l++;
        j++;
       }

       return ans;

    }
}