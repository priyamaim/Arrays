import java.util.Scanner;
public class kadanes_algorithm {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the " + (i+1) + " element : ");
            arr[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++){
            sum += arr[i];
            max=Math.max(max,sum);
            if(sum<0)sum=0;
        }
        System.out.print("The maximum sum of the sub-array in array is : " + max);
    }
}
