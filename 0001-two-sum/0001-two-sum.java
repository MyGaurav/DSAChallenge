class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i< nums.length; i++){
            int value = nums[i];
            int comp = target - value;
            if(map.containsKey(comp)){
                return new int[]{i,map.get(comp)};
            }

            map.put(value, i);
        }

        return new int[]{};
    }
}