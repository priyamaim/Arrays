import java.util.ArrayList;
import java.util.Scanner;

public class leaders_in_array {
    //A leader in an array is an element whose value is strictly greater than all elements to its right in the given array.
    // The rightmost element is always a leader.
    // The elements in the leader array must appear in the order they appear in the nums array.
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        if(n<=0) {
            sc.close();
            return;
        }
        int[] nums = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            nums[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            if(nums[i]>max) {
                list.add(nums[i]);
                max = nums[i];
            }
        }
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i) + " ");
        }
        sc.close();
    }
}
