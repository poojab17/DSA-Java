class Solution {
    public long countSubarrays(int[] nums, long k) {
        long sum = 0;

        long c = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            while (sum * (right - left + 1) >= k) {
               
                sum -= nums[left++];
                 
            }
            c += right - left + 1;

           

        }
        return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna