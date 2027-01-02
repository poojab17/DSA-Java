class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int s_largest = -1;

        for(int i =0; i<s.length(); i++){
            int c = s.charAt(i);
            if(Character.isDigit(c)){
                int d = c - '0';
               
                if(d > largest){
                    s_largest = largest;
                    largest = d;
                }

                else if(d < largest && d > s_largest){
                    s_largest = d;
                }
            }
        }
        return s_largest;
    }
}