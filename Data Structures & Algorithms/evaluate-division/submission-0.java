class Solution {
    HashMap<String,HashMap<String,Double>> graph =new HashMap<>();
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        
        for(int i=0;i<equations.size();i++){
            List<String> list = equations.get(i);
            String a=list.get(0);
            String b=list.get(1);
            
            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1/values[i]);
        }
        double result[]=new double[queries.size()];
        for(int j=0;j<queries.size();j++){
 
             String src = queries.get(j).get(0);
             String dst= queries.get(j).get(1);
           if (!graph.containsKey(src) || !graph.containsKey(dst)) {
                result[j] = -1.0;                          // unknown variable
            } else {
                result[j] = dfs(src, dst, new HashSet<>());
            }
             
        }

        return result;
        
    }
private double dfs(String node, String dst, Set<String> visited) {
    if(node.equals(dst))return 1.0;
    visited.add(node);
    for(Map.Entry<String,Double> entry : graph.get(node).entrySet()){
       String neigh=entry.getKey();
       double ratio= entry.getValue();
       if (visited.contains(neigh)) continue;
       double rest =dfs(neigh,dst,visited) ;
       if(rest !=-1.0){
            return ratio * rest;
       }

    }

    return -1.0;
  
}
}