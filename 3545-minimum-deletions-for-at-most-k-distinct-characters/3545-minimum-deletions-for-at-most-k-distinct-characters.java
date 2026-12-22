class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            Character x=s.charAt(i);
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int n=map.size();
        if(k>=n) return 0;
        int remove=n-k;
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);
        int sum=0;
        for(int i=0;i<remove;i++){
            sum+=freq.get(i);
        }
        return sum;
    }
}