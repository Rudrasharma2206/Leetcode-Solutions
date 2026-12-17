class Solution {
    public int[] twoSum(int[] arr, int target) {
        int i=0;
        int j=1;
        int[] ans=new int[2];
        while(i<arr.length && j<arr.length){
            int sum=target-arr[i];
            if(sum==arr[j]){
                ans[0]=i;
                ans[1]=j;
                break;
            }
            if(j==arr.length-1){
                i++;
                j=i+1;
                
            }
            else{
                j++;
            }

            
            

        }
        return ans;
    }
}