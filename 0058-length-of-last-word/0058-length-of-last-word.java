class Solution {
    public int lengthOfLastWord(String s) {
        int count = 0;
        String[] arr = s.trim().split("\\s+");
         if (arr[0].isEmpty()) {
            return 0;

         }
        String last = arr[arr.length-1];
        
        return last.length();

    }
}