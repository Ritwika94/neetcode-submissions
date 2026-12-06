class Solution {
    List<List<String>> res=new ArrayList();
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, Set<String>> graph = new HashMap<>();   
        Map<String, String> emailToName = new HashMap<>(); 
        for(int i =0;i<accounts.size();i++){
            List<String> list = accounts.get(i);
            String name = list.get(0);
            String first =list.get(1);
            for(int j=1;j<list.size();j++){
                String email = list.get(j);
                graph.putIfAbsent(email, new HashSet<>());
                emailToName.put(email,name);
                graph.get(email).add(first);
                graph.get(first).add(email);

            }
        }
        Set<String> visited=new HashSet();
        for(String key : graph.keySet()){
            if(!visited.contains(key)){
                List<String> component =new ArrayList();
                dfs(key,visited,graph,component);
                Collections.sort(component);
                component.add(0,emailToName.get(key));
                res.add(component); 
                }
        }
    
    return res;
            
    }
    public void dfs(String email,Set<String> visited,   Map<String, Set<String>> graph,List<String> component) {
        visited.add(email);
        component.add(email);
        for(String next : graph.get(email)){
            if(!visited.contains(next)){
                dfs(next,visited,graph,component);
            }
        }
    }
}
