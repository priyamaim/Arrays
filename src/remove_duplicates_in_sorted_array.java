import java.util.Scanner;

public class remove_duplicates_in_sorted_array {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Array has no elements : ");
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            arr[i]=sc.nextInt();
        }
        int count=1;
        for(int i=1;i<n;i++){
            if(arr[i]!=arr[i-1]){
                arr[count]=arr[i];
                count++;
            }
        }
        for(int i=0;i<count;i++){
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
