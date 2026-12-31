import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class two_sum_variety_2 {
    static void main() {
        //variety 2: give the indices of elements without distorting their order.(hashmap)O(nlogn)[in absolute worst case] and O(n)[best and avg case].
        //(nlogn)(worst)->here logn is due to same key when hash starts storing in likedlist and the in red black tree that takes logn to search or insert.

        Scanner sc = new Scanner(System.in);
        int[] arr = {-1, -3, 0, 4, 1, 2, 6, -2, 1, -1};

        System.out.print("Enter the target value: ");
        int target = sc.nextInt();
        sc.close();

        //Map stores <Element Value, Original Index>
        Map<Integer, Integer> map = new HashMap<>();
        boolean isThere=false;

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            //Check if the required number has already been seen
            if (map.containsKey(complement)) {
                System.out.println("The elements are: " + complement + " and " + arr[i]);
                System.out.println("At original indices: " + map.get(complement) + " and " + i);
                isThere=true;
            }

            //Store the current number and its index for future checks
            map.put(arr[i], i);
        }
        if(!isThere)
        System.out.println("There's no pair to give sum equal to required target: " + target);

    }
}
