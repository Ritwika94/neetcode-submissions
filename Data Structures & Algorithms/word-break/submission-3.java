class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n =s.length();
        boolean dp[]=new boolean[n+1];
        HashSet<String> hset =new HashSet<>(wordDict);
        dp[0]=true;
        for(int i =0;i<=n;i++){
            if(!dp[i])
            continue;

            for(String word : hset){
                int len =word.length();
                int end =i+len;
                if(end >n) continue;
                String s1 =s.substring(i,end);
                if(hset.contains(s1)){
                    dp[end]=true;
                }
            }

        }

        return dp[n];

    }
}
