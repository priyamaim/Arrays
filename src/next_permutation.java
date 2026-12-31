public class next_permutation {
    static void main() {
        int[] arr={2,1,5,4,3,0,0};
        int n=arr.length;
        int bp=-1;//break point
        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                bp=i;
                break;
            }
        }
        if(bp==-1){
        for(int i=n-1;i>bp;i--){
            if(arr[i]>arr[bp]){
                int temp=arr[i];
                arr[i]=arr[bp];
                arr[bp]=temp;
                break;
            }
        }}
        //if bp==-1->e.g. arr={5,4,3,2,1} so next permutation is generally given by its reverse.
        //however its next permutation doesn't exist.
        int left=bp+1;
        int right=n-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
