import java.util.Scanner;

public class majority_element_1 {
    static void main() {
        // majority element exists more than n/2 times. Also it's guarenteed that it exist.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Array has no elements : ");
            return;
        }
        int[] nums = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            nums[i]=sc.nextInt();
        }
        //Boyer-Moore-voting algorithm:
        int count=0;
        int element=0;
        for(int num:nums){//nums = [2, 1, 2, 3, 2]-> Worst case when non-majority alternatively present with majority.
            if(count==0){
                element=num;
                count=1;
            }
            else if(element==num)count++;
            else count--;
        }
        System.out.println("The majority element is : " + element);
        /*
        Arrays.sort(nums);
        int n= nums.length;
        return nums[n/2];
         */
    }
}
