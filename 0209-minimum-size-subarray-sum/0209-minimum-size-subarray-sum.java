class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum =0;
        int left = 0;
        int right = 0;
        int min_len = Integer.MAX_VALUE;
       for(right = 0; right < nums.length; right++){
        sum += nums[right];
        while(sum >= target){
            min_len = Math.min(min_len, right-left + 1);
            sum -= nums[left];
            left++;
        }

        
       }
       if(min_len == Integer.MAX_VALUE){
            min_len = 0;
       }
       return min_len;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna