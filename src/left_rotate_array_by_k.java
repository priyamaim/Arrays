import java.util.Scanner;
public class left_rotate_array_by_k {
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
        System.out.print("Enter the no. of elements to rotate : ");
        int k= sc.nextInt();
        k=((k%n)+n)%n;//if k>n or k<n

        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);

        System.out.println("The rotated array is : ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void reverse(int[] arr,int i, int j){
        while(i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}
