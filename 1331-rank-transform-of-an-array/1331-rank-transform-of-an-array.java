class Solution {
    public int[] arrayRankTransform(int[] arr) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        HashMap<Integer, Integer> map = new HashMap<>();


        for(int num : arr){
            heap.offer(num);
        }


        int rank = 1;

        while(!heap.isEmpty()){
            int num = heap.poll();

            if(!map.containsKey(num)){
                map.put(num, rank);
                rank++;
            }
        }
        int[] temp=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            temp[i]=map.get(arr[i]);
        }
        return temp;
    }
}