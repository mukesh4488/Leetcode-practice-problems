class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left =0;
        int ans =0;
        int temp = 0;
        for(int r=0; r<arr.length;r++){
            temp +=arr[r]; 
            if(r-left==k){
                temp = temp - arr[left];
                left++;
            }
            if(r-left+1 == k){
                if(temp/k >= threshold){
                    ans++;
                }
            }
        }
        return ans;
    }
}