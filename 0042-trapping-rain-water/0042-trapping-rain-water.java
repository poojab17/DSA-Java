class Solution {
    public int trap(int[] height) {

        int n = height.length;
        int left_max = height[0];
        int[] left = new int[n];

        for(int i = 0 ; i< n; i++){
            left_max = Math.max(height[i], left_max);
            left[i] = left_max;
            System.out.print(left[i] + " ");
        }
System.out.println();
        int right_max = height[n-1];
        int[] right = new int[n];

        for(int i = n-1 ; i >=0; i--){
            right_max = Math.max(height[i], right_max);
            right[i] = right_max;
            System.out.print(right[i] + " ");
        }

        int water =0;

        for(int i=0; i<n; i++){
            water += Math.min(right[i], left[i]) - height[i];
        }
        return water;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna