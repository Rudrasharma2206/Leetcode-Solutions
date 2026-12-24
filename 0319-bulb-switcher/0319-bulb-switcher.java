class Solution {
    public int bulbSwitch(int n) {
        if(n==0 || n==1) return n;
        int count=0;
        for(int i=1;i<=n;i++){
            int x=(int)Math.sqrt(i);
            if(x*x==i) count++;
        }
        return count;
    }
}