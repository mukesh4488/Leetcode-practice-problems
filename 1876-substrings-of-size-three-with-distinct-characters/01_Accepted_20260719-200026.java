class Solution {
    public int countGoodSubstrings(String s) {
        int l=0;
        String temp="";
        int ans=0;
        int n = s.length();
        for(int r=0;r<n;r++){
            temp+=s.charAt(r);
            if(r-l==3){
                temp=temp.substring(1);
                l++;
            }
            if(r-l+1==3){
                char a = temp.charAt(0);
                char b = temp.charAt(1);
                char c = temp.charAt(2);

                if(a!=b && b!=c && c!=a){
                    ans++;
                }
            }
        }
        return ans;
    }
}