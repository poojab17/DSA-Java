class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        int chain = 1;
        int first = pairs[0][1];
        int last = 0;

        for (int i = 1; i < pairs.length; i++) {
            last = pairs[i][0];
            if (last > first) {
                first = pairs[i][1];
                chain++;
            }
        }
        return chain;
    }
}