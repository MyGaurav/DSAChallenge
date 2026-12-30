class Solution {
    public int longestConsecutive(int[] nums) {
    if (nums.length == 0) return 0;

    Set<Integer> numSet = new HashSet<>();
    for (int num : nums) {
        numSet.add(num);
    }

    int longestStreak = 0;

    for (int num : numSet) {
 
        if (!numSet.contains(num - 1)) {
            
            int length = 1;

            while (numSet.contains(num + 1)) {
                num++;
                length++;
            }

            longestStreak = Math.max(longestStreak, length);
              if (longestStreak > numSet.size() / 2) break;
        }
    }
    return longestStreak;
}
}