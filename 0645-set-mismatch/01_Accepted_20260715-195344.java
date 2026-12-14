class Solution {
    public int[] findErrorNums(int[] nums) {
        int missing = 0;
        int duplicate = 0;
        HashSet<Integer> h = new HashSet<>();
        for(int i=0; i<nums.length;i++){
            if(h.contains(nums[i])){
                duplicate = nums[i];
            }
            else{
                h.add(nums[i]);
            }
        }
        for(int i=1; i<=nums.length; i++){
            if(!h.contains(i)){
                missing = i;
            }
        }
        int[] ans = {duplicate , missing};
        return ans; 
    }
}