import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class four_sum_four_arrays {
    public static void printFourSumTuples(int[] nums1, int[] nums2, int[] nums3, int[] nums4, int target) {
        // Map stores <Pair Sum (a + b), List of index pairs [i, j]>
        Map<Integer, List<int[]>> pairSumMap = new HashMap<>();

        // 1. Store all [i, j] index pairs for each sum in nums1 + nums2
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                int sum = nums1[i] + nums2[j];
                pairSumMap.computeIfAbsent(sum, k -> new ArrayList<>()).add(new int[]{i, j});
            }
        }

        boolean found = false;

        // 2. Match complements from nums3 + nums4 and print each full tuple
        for (int k = 0; k < nums3.length; k++) {
            for (int l = 0; l < nums4.length; l++) {
                int complement = target - (nums3[k] + nums4[l]);

                if (pairSumMap.containsKey(complement)) {
                    found = true;
                    for (int[] pair : pairSumMap.get(complement)) {
                        int i = pair[0];
                        int j = pair[1];
                        System.out.println(
                                "Values: [" + nums1[i] + ", " + nums2[j] + ", " + nums3[k] + ", " + nums4[l] + "] " +
                                        "-> Indices: [" + i + ", " + j + ", " + k + ", " + l + "]"
                        );
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No valid tuples exist for target: " + target);
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2};
        int[] nums2 = {-2, -1};
        int[] nums3 = {-1, 2};
        int[] nums4 = {0, 2};
        int target = 1;

        printFourSumTuples(nums1, nums2, nums3, nums4, target);
    }

}
