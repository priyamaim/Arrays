import java.util.Scanner;

public class pascals_triangle_row {
    static void main() {
        Scanner sc = new Scanner(System.in);
        //give the value at n=N & r=R in pascal's triangle
        System.out.print("ENTER THE NO. OF ROW : ");
        int n=sc.nextInt();
        if(n<=0){
            System.out.print("Enter the valid row number");
            sc.close();
            return;
        }
        n -=1;
        long res=1;
        for(int i=0;i<=n;i++){
            System.out.print(res + " ");
            res *= (n-i);
            res /= (i+1);
        }
        sc.close();
    }
}
