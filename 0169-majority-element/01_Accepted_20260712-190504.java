class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> h = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int key = nums[i];
            h.put(key,h.getOrDefault(key,0)+1);
        }
        int m = nums.length/2;
        int ans = 0;
        for(int c:h.keySet()){
            int val = h.get(c);
            if(val > m){
                return c;
            }
        }
        return ans;
    }
}