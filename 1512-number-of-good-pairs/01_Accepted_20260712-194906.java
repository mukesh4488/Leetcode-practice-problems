class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap <Integer,Integer> h =new HashMap<>();
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(h.containsKey(nums[i])){
                ans = ans + h.get(nums[i]);
                h.put(nums[i],h.get(nums[i])+1);
            }
            else{
                h.put(nums[i],1);
            }
        } 
        return ans;
    }
}