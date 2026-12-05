class Solution {
    public int minimumEffortPath(int[][] heights) {
        int min = Integer.MAX_VALUE;
        PriorityQueue<int[]> pq= new PriorityQueue<>((a,b)->a[2]-b[2]);
        int[][] best = new int[heights.length][heights[0].length];
        for (int[] row : best) Arrays.fill(row, Integer.MAX_VALUE);
        best[0][0] = 0;
        int effort = 0;
        int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        pq.offer(new int[]{0,0,0});

        while(!pq.isEmpty()){
            int[] arr =pq.poll();
            int r =arr[0];
            int c=arr[1];
            int cost=arr[2];
            if(arr[0]==heights.length-1 && arr[1]==heights[0].length-1){
                return cost;
            }
            for(int[] d :dirs){
                int nr= r+d[0];
                int nc = c+d[1];
                if(isSafe(nr,nc,heights)){
                    int next = Math.max(cost, Math.abs(heights[r][c] -                         heights[nr][nc]));

                    if(next<best[nr][nc]){
                        best[nr][nc]=next;
                        pq.offer(new int[]{nr,nc,next});
                    }
                }
                

            
            }

          
            
            
        }
          return 0;
        
    }

    public boolean isSafe(int r, int c,int[][] heights){
        if(r>=0 && c>=0 && r<heights.length && c< heights[0].length){
            return true;
        }

        return false;
    }
}