import java.util.Scanner;

public class maximum_product_subarray {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.print("Array has no elements : ");
            sc.close();
            return;
        }
        int[] nums = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            nums[i]=sc.nextInt();
        }
        long prefixproduct=1;
        long suffixproduct=1;
        long max=Long.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(prefixproduct==0)prefixproduct=1;
            if(suffixproduct==0)suffixproduct=1;
            prefixproduct *= nums[i];
            suffixproduct *= nums[n-i-1];
            max=Math.max(max,Math.max(prefixproduct,suffixproduct));
        }
        System.out.print("THE MAXIMUM PRODUCT OF A SUBARRAY IN GIVEN ARRAY IS : " + max);
        sc.close();
    }
}
