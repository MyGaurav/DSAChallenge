class Solution {
    public String reverseWords(String s) {
        String[] rev = s.trim().split("\\s+");
        StringBuilder ans = new StringBuilder();

        for(int i = rev.length-1; i>=0; i--){
            ans.append(rev[i]);
            if(i>0){
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}