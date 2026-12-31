class Solution {
    public int longestPalindrome(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray()){
            map.merge(c,1,Integer::sum);
        }
        boolean odd = false;
        int length = 0;
        for(int val : map.values()){
            if(val % 2 == 0){
                length += val;
            }else{
                length += val - 1;
                odd = true;
            }
        }
        if(odd){
            length +=1;
        }
        return length;
    }
}