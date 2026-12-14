class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        for(int i=0;i<nums.length/2;i++){
            int temp=nums[i];
            nums[i]=nums[n-i-1];
            nums[n-i-1]=temp;
        }
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }
    public void reverse(int[] nums,int left,int right){
        for(int i=0;i<(right-left+1)/2;i++){
            int temp=nums[left+i];
            nums[left+i]=nums[right-i];
            nums[right-i]=temp;
        }

    }
    
}