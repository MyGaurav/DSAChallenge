class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map = new HashMap<>();
         List<Integer> list = new ArrayList<>();
        for(int val : nums1){
            map.merge(val,1,Integer::sum);
        }

        for(int num : nums2){
            if(map.containsKey(num) && map.get(num) >0){
                list.add(num);
                map.put(num , map.get(num)-1);
            }
        }
        int[] arr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }
}