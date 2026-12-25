class Solution {
    public int[][] kClosest(int[][] points, int k) {
        List<int[]> list=new ArrayList<>();
        for(int i=0;i<points.length;i++){
            int sum=0;
            sum+=(points[i][0]*points[i][0])+(points[i][1]*points[i][1]);
            list.add(new int[] {
                sum,i
            });
        }
        Collections.sort(list, (a, b) -> a[0] - b[0]);
        int[][] res = new int[k][2];
        for(int i = 0; i < k; i++){
            int index = list.get(i)[1];
            res[i] = points[index];
        }
        return res;
    }
}