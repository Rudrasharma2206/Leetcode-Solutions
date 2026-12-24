class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
       
        if(k>nums.length) return nums;
        int[] ans=new int[k];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Integer> heap=new PriorityQueue<>((e1,e2) ->map.get(e1)-map.get(e2));
        for(int ele : map.keySet()){
            heap.add(ele);
            if(heap.size()>k) heap.poll();
        }
        int i=0;
        while(!heap.isEmpty()){
            ans[i]=heap.poll();
            i++;
        }
        return ans;


    }
}