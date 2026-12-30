import java.util.Scanner;

public class pascals_triangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER THE NO. OF ROW : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.print("Enter the valid row number");
            sc.close();
            return;
        }
        for(int k=0;k<n;k++) {
            long res=1;
            for (int i = 0; i <= k; i++) {
                System.out.print(res + " ");
                res *= (k - i);
                res /= (i + 1);
            }
            System.out.println();
        }
        sc.close();
    }
}
