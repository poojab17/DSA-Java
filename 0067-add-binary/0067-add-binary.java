class Solution {
    public String addBinary(String a, String b) {
        
        StringBuilder ans = new StringBuilder();

        int al = a.length()-1; 
        int bl = b.length() -1;
        int carri = 0;

        while(al>=0 || bl>=0 || carri !=0){
            int sum = carri;
            if(al >=0){
            sum += a.charAt(al) - '0';
            }

            if(bl >= 0){
            sum += b.charAt(bl) - '0';
            }

            ans.append(sum%2);
            carri = sum /2;
            al--;
            bl--;

        }
        return ans.reverse().toString();

        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna