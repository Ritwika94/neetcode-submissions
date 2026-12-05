class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i =0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int i =0;i<edges.length;i++){
            list.get(edges[i][0]).add(edges[i][1]);
            list.get(edges[i][1]).add(edges[i][0]);
        }
        int height[]=new int[n];
        int min =Integer.MAX_VALUE;
        for(int i =0;i<n;i++){
            height[i]=dfs(i, -1, list);
            min =Math.min(min,height[i]);
        }
        List<Integer> res = new ArrayList<>();
        for(int i =0;i<n;i++){
            if(height[i]==min){
                res.add(i);
            }
       
        }

        return res;
        
    }

    static int dfs(int node, int parent, List<List<Integer>> adj) {
        int ht = 0;
        List<Integer> list=adj.get(node);
        for(int n : list){
            if(n==parent) continue;
            int h=dfs(n,node,adj);
            ht =Math.max(ht, h+1);
        }

        return ht;
    }
}