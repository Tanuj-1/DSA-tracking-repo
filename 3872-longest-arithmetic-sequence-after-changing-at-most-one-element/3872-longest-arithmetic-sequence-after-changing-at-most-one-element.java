class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Initialize
        left[0] = 1;
        right[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = 2;
        }
        for (int i = 0; i < n - 1; i++) {
            right[i] = 2;
        }
        // Step 1: Build left DP
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }
        // Step 2: Build right DP
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
        // Step 3: Initial answer
        int ans = Math.max(left[n - 2],
                           right[1]) + 1;
        // Step 4: Try replacing each middle element
        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];
            // Extend either side
            int current = Math.max(
                left[i - 1],
                right[i + 1]
            ) + 1;
            // Try joining both sides
            if (d % 2 == 0) {
                d /= 2;
                int l = 1;
                int r = 1;
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }
                if (i + 2 < n &&
                    nums[i + 2] - nums[i + 1] == d) {

                    r = right[i + 1];
                }

                current = Math.max(
                    current,
                    l + r + 1
                );
            }

            ans = Math.max(ans, current);
        }

        return ans;
    }
}
