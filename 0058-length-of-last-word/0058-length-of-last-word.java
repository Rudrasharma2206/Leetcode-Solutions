class Solution {
    public int lengthOfLastWord(String s) {
        int i=s.length()-1;
        int ans=0;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        ans=i;
        while(ans>=0 && s.charAt(ans)!=' '){
            ans--;
        }
        return i-ans;

    }
}