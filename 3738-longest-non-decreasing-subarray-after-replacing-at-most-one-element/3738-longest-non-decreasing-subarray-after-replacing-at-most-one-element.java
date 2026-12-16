class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate non-decreasing lengths from left
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate non-decreasing lengths from right
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        // Find the maximum possible length
        for (int i = 0; i < n; i++) {

            // Replace current element and extend left
            int l = (i > 0) ? left[i - 1] + 1 : 1;

            // Replace current element and extend right
            int r = (i < n - 1) ? right[i + 1] + 1 : 1;

            ans = Math.max(ans, Math.max(l, r));

            // Connect left and right parts
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        // Also consider the original array without replacement
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        return ans;
    }
}