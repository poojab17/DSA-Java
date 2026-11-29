class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char char1 = s.charAt(i);
            char char2 = t.charAt(i);

            if(map1.containsKey(char1)){
                if(map1.get(char1) != char2){
                    return false;
                }
            }

            else{
                map1.put(char1, char2);
            }

              if(map2.containsKey(char2)){
                if(map2.get(char2) != char1){
                    return false;
                }
            }

            else{
                map2.put(char2, char1);
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna