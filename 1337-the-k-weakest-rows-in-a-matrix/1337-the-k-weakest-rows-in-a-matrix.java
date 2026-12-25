class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        List<int[]> list=new ArrayList<>();
        for(int i=0;i<mat.length;i++){
            int soldier=0;
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==0) break;
                soldier++;
            }
            list.add(new int[]{
                soldier,i
            });
        }
        Collections.sort(list,(e1,e2) -> {
            if(e1[0]==e2[0]) return e1[1]-e2[1];
            return e1[0]-e2[0];
        });
        int[] res=new int[k];
        for(int i=0;i<k;i++){
            res[i]=list.get(i)[1];
        }
        return res;
    }
}