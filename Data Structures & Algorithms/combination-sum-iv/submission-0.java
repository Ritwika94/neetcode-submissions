class Solution {
    int count=0;
    public int combinationSum4(int[] nums, int target) {
        int dp[]=new int[target+1];
        dp[0]=1;
        for(int i =0;i<=target;i++){
            for(int n:nums){
                if(n<=i){
                    dp[i]+=dp[i-n];
                }
            }
        }

        return dp[target];
    }
    
}