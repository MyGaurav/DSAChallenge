
class Solution {
    public int[] findDiagonalOrder(int[][] mat) {

        if(mat.length == 0 || mat[0].length == 0){
            return new int[0];
        }

        int m = mat.length;
        int n = mat[0].length;

        int[] arr = new int[m * n];

        Map<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                map.computeIfAbsent(i + j, k -> new ArrayList<>()).add(mat[i][j]);
                   
            }
        }
        int idx = 0;

        for(int i = 0; i < m + n - 1; i++){

            List<Integer> list = map.get(i);
            if(i % 2 == 0){
                Collections.reverse(list);
            }
            for(int val : list){
                arr[idx++] = val;
            }
        }
        return arr;
    }
}
