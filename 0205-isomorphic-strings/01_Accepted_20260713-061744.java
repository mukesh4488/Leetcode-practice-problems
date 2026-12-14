class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap <Character,Character> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            char ss = t.charAt(i);
            if(map.containsKey(ch)){
                if(map.get(ch) != ss){
                return false;
            }
            }else{
                if(map.containsValue(ss)){
                    return false;
                }    
                map.put(ch,ss);
            }
        }
        return true;
    }
}