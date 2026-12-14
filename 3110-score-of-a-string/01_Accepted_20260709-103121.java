class Solution {
    public int scoreOfString(String s) {
        int ans = 0;
        int temp = 0;
        for(int i=0 ; i< s.length() -1 ; i++){
            int a = s.charAt(i);
            int b = s.charAt(i+1);
            int c = Math.abs(a - b);
            temp = temp + c;
        }
        return temp;
    }
}