public class max_consecutive_ones {
    static void main() {
        int[] arr={1,1,0,0,1,1,1,0,0,1,0,1,1};
        int n=arr.length;
        int max=0;
        int current=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                current++;
                max=Math.max(max,current);
            }
            else current=0;
        }

        // 2. Handle circular wrap-around
        // If max == n, the entire array is 1s, so no need to check wrap-around
        if(max<n && arr[n-1]!=0 && arr[0]!=0){
            int prefix=0;
            while(prefix<n && arr[prefix]==1)prefix++;
/*
            int suffix=0;
            while(suffix<n && arr[n-suffix-1]==1)suffix++;
            max=Math.max(max,prefix+suffix);
*/
            max=Math.max(max,prefix+current);//current will get the occurence of last consecutive ones and work as suffix.
        }
        System.out.printf("Maximum no. of consecutive 1's is : %d", max);
    }
}
