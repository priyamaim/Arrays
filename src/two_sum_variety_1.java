import java.util.Arrays;
import java.util.Scanner;
public class two_sum_variety_1 {
    static void main() {
        //variety 1: simply give elements that sum to give target.(2 pointer)O(n+nlogn)

        Scanner sc = new Scanner(System.in);
        int[] arr={-1,-3,0,4,1,2,6,-2,1,-1};
        System.out.print("Enter the target value : ");
        int target = sc.nextInt();
        Arrays.sort(arr);
        int i=0;
        int j=arr.length-1;
        boolean isThere=false;
        while(i<j){
            if(arr[i]+arr[j]>target)j--;
            else if(arr[i]+arr[j]<target)i++;
            else {
                isThere=true;
                System.out.println("the elemnts are : " + arr[i] + " and " + arr[j]);
                i++;
                j--;
                while(i<j && arr[i]==arr[i-1])i++;
                while(i<j && arr[j]==arr[j+1])j--;
            }
        }
        if(!isThere)
        System.out.print("There's no. pair to give sum equal to required target : "+target);
        sc.close();
    }
}
