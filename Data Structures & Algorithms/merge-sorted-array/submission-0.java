class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=0,j=0;
        while(i<m && j<n){
            
             if(nums1[i]>nums2[j]){
                int p =0;
                int temp =nums2[j];
                nums2[j]=nums1[i];
                nums1[i]=temp;
                while (p + 1 < n && nums2[p] > nums2[p + 1]) {
                int t = nums2[p];
                nums2[p] = nums2[p + 1];
                nums2[p + 1] = t;
                p++;
            }

            }
            i++;
        }
        while(j<n){
            nums1[i]=nums2[j];
            i++;
            j++;
        }
    }
}