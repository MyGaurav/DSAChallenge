class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i< nums.length;i++){
            int value = nums[i];
            if(map.containsKey(value)){
                int j = map.get(value);
                if(Math.abs(i-j) <= k){
                    return true;
                }
            }
            map.put(value,i);
        }
        return false;
    }
}