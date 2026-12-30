import java.util.Scanner;
public class pascal_triangle_value_retrieval {
    static void main() {
        Scanner sc = new Scanner(System.in);
        //give the value at n=N & r=R in pascal's triangle
        System.out.print("ENTER THE NO. OF ROW : ");
        int n=sc.nextInt();
        System.out.print("ENTER THE NO. OF COLOUMN : ");
        int r=sc.nextInt();
        System.out.print("The required value is : " + combination(n-1,r-1));

    }
    static int combination(int n,int r){
        int res=1;
        for(int i=0;i<r;i++){//An efficient way of finding combination.Let n=10 & r=3 -> nCr=10*9*7/(1*2*3)
            res= res*(n-i);
            res=res/(i+1);
        }
        return res;

    }
}
