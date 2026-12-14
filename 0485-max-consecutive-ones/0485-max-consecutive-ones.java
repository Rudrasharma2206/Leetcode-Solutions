class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
         int n=nums.length;
        int ans=0;
        int max=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                ans++;
                max=Math.max(ans,max);
            }
            else{
                ans=0;
            }


        }
        return max;
    }
}