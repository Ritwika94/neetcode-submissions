class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n=nums.length;
    
        int sum =0 ,max =0;
        for(int x :nums){
            sum+=x;
            max=Math.max(x,max);
        }
        if(k<=0 || sum%k !=0) return false;
        int each = sum/k;
        if (max > each) return false;
        List<Integer> list = new ArrayList();
        return find(nums,new boolean[n],each,0 ,k,0);
        
    }
    public boolean find(int[] nums,boolean[]visited,int target,int sum,int k,int start){
        if(k==1) return true;
        if(sum == target){
            return find(nums,visited,target,0,k-1,0);
        }
        for(int i =start ;i<nums.length;i++){
            if(visited[i] || sum+ nums[i]>target) continue;
            visited[i]=true;
            if(find(nums,visited,target,sum+nums[i],k,i+1))  
                return true;
            visited[i]=false;
        }

        return false;

        

        
    }
}