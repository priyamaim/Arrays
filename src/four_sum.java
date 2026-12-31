import java.util.Arrays;
import java.util.Scanner;

public class four_sum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] arr={-1,-3,0,4,1,2,6,-2,1,-1};
        int n=arr.length;
        System.out.print("Enter the target value : ");
        int target = sc.nextInt();
        Arrays.sort(arr);
        boolean isThere=false;
        for(int i=0;i<n-3;i++){
            if(i>0 && arr[i]==arr[i-1])continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && arr[j]==arr[j-1])continue;
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum=(long)arr[i]+arr[j]+arr[k]+arr[l];
                    if(sum==target){
                        System.out.println("the quadruplet is: " + arr[i]+ " " +arr[j] + " " + arr[k] + " " + arr[l]);
                        k++;
                        l--;
                        while(k<l && arr[k]==arr[k-1])k++;
                        while(k<l && arr[l]==arr[l+1])l--;
                        isThere=true;
                    }
                    else if(sum<target)k++;
                    else l--;
                }
            }
        }
        if(!isThere)
            System.out.print("NO QUADRUPLET EXIST TO GIVE SUM EQUAL TO : " + target);
        sc.close();
    }
}
