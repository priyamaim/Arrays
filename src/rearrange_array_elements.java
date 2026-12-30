import java.util.Scanner;

public class rearrange_array_elements {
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
         int countpositive=0;
         int countnegative=1;
         int[] arr = new int[nums.length];

         for(int num : nums){
             if(num>0){
                 arr[countpositive]=num;
                 countpositive += 2;
             }
             else {
                 arr[countnegative]=num;
                 countnegative += 2;
             }
         }
         for(int i=0;i<n;i++){
             System.out.print(arr[i] + " ");
         }
         sc.close();
    }
}
