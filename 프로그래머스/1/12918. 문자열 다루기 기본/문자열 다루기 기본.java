class Solution {
    public boolean solution(String s) {
        boolean answer = true;
        if(s.length() == 4 || s.length() == 6){
            for(int i = 0; i < s.length(); i++){
                char h = s.charAt(i);
                if(h < '0' || h > '9'){
                    answer = false;
                }
            }
            
            
        }
        else{
            answer = false;
        }
        return answer;
    }
}