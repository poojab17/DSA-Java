class Solution {
    public int firstMatchingIndex(String s) {
        int index = -1;

        int left = 0;
        int right = s.length()-1;

        while(left <= right){
            if(s.charAt(right) == s.charAt(left)){
                index = left;
                break;
            }

            left++;
            right--;
        }
        return index;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna