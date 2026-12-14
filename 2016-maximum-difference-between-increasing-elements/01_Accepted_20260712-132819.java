class Solution {
    public int maximumDifference(int[] nums) {
        int n = nums.length;
        int diff = -1;
        int minele = nums[0];
        for(int i=1; i<n;i++){
            if(nums[i] > minele){
                int temp = nums[i] - minele;
                diff = Math.max(temp , diff);
            }else{
                minele = nums[i];
            }
        }
        return diff;
    }
}