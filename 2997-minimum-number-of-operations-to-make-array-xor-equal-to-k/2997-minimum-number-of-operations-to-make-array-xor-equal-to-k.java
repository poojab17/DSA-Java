class Solution {
    public int minOperations(int[] nums, int k) {
        int res = nums[0];

        for(int i = 1; i< nums.length ; i++){
            res = res ^ nums[i];
        }

        int ans = res^k;
        return Integer.bitCount(ans);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna