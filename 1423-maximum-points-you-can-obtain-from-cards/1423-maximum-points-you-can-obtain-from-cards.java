class Solution {
    public int maxScore(int[] nums, int k) {
        int curr=0;
        int n=nums.length;
        for(int i=0;i<k;i++){
            curr+=nums[i];
        }
        int max=curr;
        int j=n-1;
        for(int i=k-1;i>=0;i--){
            curr=curr+nums[j]-nums[i];
            max=Math.max(curr,max);
            j--;
        }
        return max;

    }
}