public class find_missing_number {
    static void main() {
        int[] arr= {0,2,3,1,4};
        int n=arr.length;
        int totalsum=(n*(n+1))/2;
        for(int i=0;i<n;i++){
            totalsum -= arr[i];
        }
        System.out.print("the nissing no. is : " + totalsum);
    }
}
