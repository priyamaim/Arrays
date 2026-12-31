import java.util.Arrays;
import java.util.Scanner;

public class three_sum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] arr={-1,-3,0,4,1,2,6,-2,1,-1};
        int n=arr.length;
        System.out.print("Enter the target value : ");
        int target = sc.nextInt();
        Arrays.sort(arr);

        boolean isThere=false;
        for(int i=0;i<n-2;i++){
            if(i>0 && arr[i]==arr[i-1])continue;
            int j=i+1;
            int k=n-1;

            while(j<k){
                int sum = arr[i]+arr[j]+arr[k];
                if(sum==target){
                    isThere=true;
                    System.out.println("The triplet is : " +arr[i]+" "+arr[j]+" "+arr[k]);
                    j++;
                    k--;
                    while(j<k && arr[j]==arr[j-1])j++;
                    while(j<k && arr[k]==arr[k+1])k--;
                }
                else if(sum<target)j++;
                else k--;
            }
        }
        if(!isThere)
            System.out.print("no triplet exists to give target : " + target);
        sc.close();
    }
}
