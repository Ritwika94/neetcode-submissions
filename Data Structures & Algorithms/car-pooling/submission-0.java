class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
      int n=trips.length;
      int event[][]=new int[2*n][2] ;
      int j =0;
      for(int i=0;i<n;i++){
        if(j<2*n){
        event[j][0]=trips[i][1];
        event[j][1]= +trips[i][0];
        j++;
        event[j][0]=trips[i][2];
        event[j][1]= -trips[i][0];
        j++;
        }
      }
    
Arrays.sort(event, (a,b) -> {
    if (a[0] != b[0])
        return Integer.compare(a[0], b[0]);

    return Integer.compare(a[1], b[1]);
});
int count =0;
    for(int i=0;i<2*n;i++){
         count+=event[i][1];
        if (count>capacity){
            return false;
        }
    }


    return true;
    }

    
}