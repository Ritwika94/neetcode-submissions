class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> stck = new Stack();
        int n=position.length;
        double pair[][]=new double[n][2];
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                pair[i][0]=position[i];
                pair[i][1]=speed[i];
            }
        }
        Arrays.sort(pair,(a,b)->Double.compare(a[0],b[0]));
        for(int i =position.length-1;i>=0;i--){
            double time= (target -pair[i][0])/pair[i][1];
            if(!stck.isEmpty()  && stck.peek()>=time){
                continue;
            }
            stck.push(time);
        }

        return stck.size();
    }
}
