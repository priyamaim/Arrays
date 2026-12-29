import java.util.ArrayList;
import java.util.Scanner;

public class intersection_of_two_sorted_arrays {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of 1st array : ");
        int n=sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the "+ (i+1) + " element : ");
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the size of 2nd array : ");
        int p=sc.nextInt();

        int[] ar = new int[p];
        System.out.println("Enter the elements of array : ");
        for(int i=0;i<p;i++){
            System.out.println("Enter the "+ (i+1) + " element : ");
            ar[i]=sc.nextInt();
        }
        ArrayList<Integer> l = intersection(arr,ar,0,0);
        int[] result = new int[l.size()];
        for(int i=0;i<l.size();i++){
            result[i]= l.get(i);
        }

        System.out.println("the intersection of the arrays are : ");
        for(int i=0;i<result.length;i++){
            System.out.print(result[i] + " ");
        }
    }
    static ArrayList<Integer> intersection(int[] a, int[] b, int i, int j ){
        ArrayList<Integer> temp = new ArrayList<>();
        while(i<a.length && j< b.length){
            if(a[i]<b[j])i++;
            else if(a[i]>b[j])j++;
            else{
                temp.add(a[i]);
                i++;
                j++;
            }
        }
        return temp;
    }
}
