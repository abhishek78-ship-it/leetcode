import java.util.*;

class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Math.abs(nums[i]);
        }
        Arrays.sort(arr);
        long ans = 0;
        int positiveCount = (n + 1) / 2;
        for (int i = 0; i < n; i++) {
            long square = (long) arr[i] * arr[i];

            if (i < n - positiveCount) {
                ans -= square;
            } else {
                ans += square;
            }
        }

        return ans;
    }
}
