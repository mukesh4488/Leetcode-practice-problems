class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap <Character,Integer> h = new HashMap<>();
        for(int i=0;i<stones.length();i++){
            char ch =stones.charAt(i);
            h.put(ch,h.getOrDefault(ch,0)+1);
        }
        int ans=0;
        for(int i=0;i<jewels.length();i++){
            char c = jewels.charAt(i);
            if(h.containsKey(c)){
                ans += h.get(c);
            }
        }
        return ans;
    }
}