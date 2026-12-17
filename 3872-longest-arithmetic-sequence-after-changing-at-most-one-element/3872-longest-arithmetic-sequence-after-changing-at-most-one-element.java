class Solution {
    public int longestArithmetic(int[] nums) {
      int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        // Without changing any element
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Change the first or last element
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Try changing each middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend the left arithmetic subarray
            ans = Math.max(ans, left[i - 1] + 1);

            // Extend the right arithmetic subarray
            ans = Math.max(ans, right[i + 1] + 1);

            // Join both sides using a suitable common difference
            if ((nums[i + 1] - nums[i - 1]) % 2 == 0) {
                ans = Math.max(ans, 3);
            }

            // Common difference determined by the left side
            if (i >= 2) {
                int d = nums[i - 1] - nums[i - 2];

                if (nums[i + 1] - nums[i - 1] == 2 * d) {
                    int r = 1;

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, left[i - 1] + 1 + r);
                }
            }

            // Common difference determined by the right side
            if (i + 2 < n) {
                int d = nums[i + 2] - nums[i + 1];

                if (nums[i + 1] - nums[i - 1] == 2 * d) {
                    int l = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    ans = Math.max(ans, l + 1 + right[i + 1]);
                }
            }
        }

        return Math.min(ans, n);  
    }
}