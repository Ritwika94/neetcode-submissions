class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int INF=Integer.MAX_VALUE;
        int prices[]=new int[n];
        
        Arrays.fill(prices, INF);
        prices[src]=0;
        
        for(int i =0;i<=k;i++){
            int next[]=prices.clone();
            for(int[]f : flights){
                int from=f[0];
                int to=f[1];
                int cost=f[2];
                if(prices[from]==INF) continue;
                if(prices[from]+cost< next[to]){
                    next[to]=prices[from]+cost;
                }
                
            }
            prices =next;
        }

        return prices[dst]==INF ?-1: prices[dst];


    }
}
