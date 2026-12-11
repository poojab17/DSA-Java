class Solution {
    public int isVowel(String s) {
        int c = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                c++;
            }
        }

        return c;
    }

    public int maxVowels(String s, int k) {
        int left = 0;
        int count = 0;

        // First window
        count = isVowel(s.substring(0, k));

        int max = count;

        for (int right = k; right < s.length(); right++) {

            if (s.charAt(left) == 'a' || s.charAt(left) == 'e' ||
                s.charAt(left) == 'i' || s.charAt(left) == 'o' ||
                s.charAt(left) == 'u') {
                count--;
            }

            if (s.charAt(right) == 'a' || s.charAt(right) == 'e' ||
                s.charAt(right) == 'i' || s.charAt(right) == 'o' ||
                s.charAt(right) == 'u') {
                count++;
            }

            left++;

            max = Math.max(max, count);
        }

        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna