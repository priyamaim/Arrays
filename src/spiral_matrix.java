import java.util.ArrayList;
import java.util.Scanner;

public class spiral_matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of rows of matrix : ");
        int m = sc.nextInt();
        System.out.print("Enter the no. of columns of matrix : ");
        int n = sc.nextInt();

        if (m <= 0||n <= 0) {
            System.out.print("Array has no elements.");
            return;
        }
        int[][] nums = new int[m][n];

        System.out.println("Enter the elements of array : ");
        for (int i = 0; i < m; i++) {
            System.out.println("Enter the " + n + " elements of " + (i + 1) + " row : ");
            for (int j = 0; j < n; j++) {
                System.out.print("Enter element " + (j + 1) + ": ");
                nums[i][j] = sc.nextInt();
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        int left = 0, right = n - 1;
        int top = 0, bottom = m - 1;

        while (left <= right && top <= bottom) {
            // Traverse right
            for (int i = left; i <= right; i++) {
                list.add(nums[top][i]);
            }
            top++;

            // Traverse down
            for (int i = top; i <= bottom; i++) {
                list.add(nums[i][right]);
            }
            right--;

            // Traverse left (check if row still exists)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    list.add(nums[bottom][i]);
                }
                bottom--;
            }

            // Traverse up (check if column still exists)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    list.add(nums[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral order:");
        for (int num : list) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}
