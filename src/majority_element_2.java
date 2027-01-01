import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class majority_element_2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Array has no elements : ");
            sc.close();
            return;
        }
        int[] nums = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            nums[i]=sc.nextInt();
        }
        //Extended Boyer-Moore-voting algorithm:
        int cnt1=0, cnt2=0;
        int ele1=Integer.MIN_VALUE;
        int ele2=Integer.MIN_VALUE;
        for(int num:nums) {
            if (cnt1 == 0 && ele2 != num) {//use arr={2,1,1,3,1,4,5,6} for ele1!=num edge case.
                cnt1++;
                ele1 = num;
            } else if (cnt2 == 0 && ele1 != num) {//use arr={2,1,1,3,1,4,5,6} for ele1!=num edge case.
                cnt2++;
                ele2 = num;
            } else if (ele1 == num) cnt1++;
            else if (ele2 == num) cnt2++;
            else {
                cnt1--;
                cnt2--;
            }
        }
        List<Integer> list = new ArrayList<>();
        int mini=n/3;
        cnt1=0;
        cnt2=0;
        for(int num:nums){
            if(ele1==num)cnt1++;
            if(ele2==num)cnt2++;
        }
        if(cnt1>mini)list.add(ele1);
        if(cnt2>mini && ele1!=ele2)list.add(ele2);

        for(int num:list){
            System.out.print(num + " ");
        }
        sc.close();
    }
}
