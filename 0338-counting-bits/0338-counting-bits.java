class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n + 1];
        
        if (n >= 0) arr[0] = 0; 
        if (n >= 1) arr[1] = 1;
        if (n >= 2) arr[2] = 1;

        for (int i = 3; i <= n; i++) {
            if (i % 2 == 0) {
                arr[i] = arr[i / 2];
            } else {
                arr[i] = arr[i / 2] + 1;
            }
        }
        return arr;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna