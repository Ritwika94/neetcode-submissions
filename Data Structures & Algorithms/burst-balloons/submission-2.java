class Solution {
    public int maxCoins(int[] nums) {
        
        int n=nums.length;
        int arr[]=new int[n+2];
        int m=n+2;
        int dp[][]=new int[m][m];
        for(int i=0;i<n;i++){
            arr[i+1]=nums[i];
        }
        arr[0]=1;
        arr[n+1]=1;

        for(int len =2;len<m;len++){
            for(int i=0;i+len<m;i++){
                int j=i+len;

                for(int k= i+1;k<j;k++){
                    int val= arr[i]*arr[k]*arr[j];
                    dp[i][j]=Math.max(dp[i][j], dp[i][k]+val+dp[k][j]);
                }
            }
        }

        return dp[0][m-1];
        
    }
}
