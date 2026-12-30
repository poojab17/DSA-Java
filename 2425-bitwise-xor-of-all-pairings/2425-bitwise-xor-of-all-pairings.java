class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int xor1 = nums1[0];
        int xor2 = nums2[0];

        for(int i=1; i<nums1.length; i++){
            xor1 = xor1 ^ nums1[i];
        }

        for(int i=1; i<nums2.length; i++){
            xor2 = xor2 ^ nums2[i];
        }

        int res = 0;

        if((nums1.length & 1) == 1){
            res = res ^ xor2;
        }

        if((nums2.length & 1) == 1){
            res = res ^ xor1;
        }
        return res;
    }

}