class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0;
        double ans = -Double.MAX_VALUE;
        double result = 0;
        int temp = 0;
        for(int r=0; r<nums.length; r++){
            temp += nums[r];
            if(r-l >= k){
                temp -= nums[l];
                l++;
            }
            if(r-l==k-1){
                ans = Math.max(ans,temp);
            }
        }
        result = ans/k;
        return result;
    }
}