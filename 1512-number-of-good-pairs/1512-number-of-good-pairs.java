class Solution {
    public int numIdenticalPairs(int[] nums) {
        int[] freq = new int[101];
        for (int num : nums) {
            freq[num]++;
        }
        int count = 0;
        for (int k : freq) {
            count += k * (k - 1) / 2;
        }
        return count;
    }
}