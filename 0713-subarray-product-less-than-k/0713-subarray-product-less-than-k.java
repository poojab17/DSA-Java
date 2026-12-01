class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int prod = 1;
        int left = 0;
        int right = 0;
        int c =0;

        if( k<= 1){
            return 0;
        }
        for(right =0; right < nums.length ; right++){
            prod *= nums[right];

            while(prod >= k){
                prod = prod / nums[left];
                left++;
            }

            c += right - left + 1;

        }
        return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna