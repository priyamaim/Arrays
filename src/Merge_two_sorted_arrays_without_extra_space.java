public class Merge_two_sorted_arrays_without_extra_space {
    static void main() {
        int[] nums1={-5,-2,4,5,0,0,0};
        int[] nums2={-3,1,8};
        int m=nums1.length;
        int n=nums2.length;

        int i=m-n-1,j=n-1,k=m-1;
        while(j>=0){
            if(i>=0 && nums1[i]<nums2[j]) {
                nums1[k] = nums2[j];
                j--;
            }
            else {
                nums1[k] = nums1[i];
                i--;
            }
            k--;
        }
        for(int ind=0;ind<m;ind++){
            System.out.print(nums1[ind] + " ");
        }
    }
}
