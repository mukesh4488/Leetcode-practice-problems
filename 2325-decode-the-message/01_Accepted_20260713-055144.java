class Solution {
    public String decodeMessage(String key, String message) {
        
        HashMap <Character,Character> map = new HashMap<>();
        int temp =97;
        for(int i=0;i<key.length();i++){
            char ch =key.charAt(i);
            if(!map.containsKey(ch) && ch!=' '){
                map.put(ch,(char)temp);
                temp++;
            }
        }
        String ans = "";
        for(int i=0;i<message.length();i++){
            if(message.charAt(i)!=' ' && map.containsKey(message.charAt(i))){
                ans = ans + map.get(message.charAt(i));
            }else{
                ans = ans + ' ';
            }
        }
        return ans;
    }
}