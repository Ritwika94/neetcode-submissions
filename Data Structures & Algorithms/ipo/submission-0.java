class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital)     {
        int n=profits.length;
        PriorityQueue<Integer> max =new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> cap =
    new PriorityQueue<>((a, b) -> Integer.compare(capital[a], capital[b]));
int maximum =0;
for (int i = 0; i < n; i++) cap.offer(i);
int total=w;
    for(int i=0;i<k;i++){
     while(!cap.isEmpty() && capital[cap.peek()]<= total){
                
                   int  prof = profits[cap.poll()];
                   max.add(prof);
                   
                   
            }
            if(max.isEmpty()) break;
            
                total+=max.poll();
            
}
            

            return total;
        
    }
}