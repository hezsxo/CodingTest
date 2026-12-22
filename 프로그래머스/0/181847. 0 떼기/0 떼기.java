class Solution {
    public String solution(String n_str) {
        String answer = "";
        int j = 0;
        for(int i = 0; i < n_str.length(); i++){
            char c = n_str.charAt(i);
            if(c != '0'){
                j = i;
                break;
            }
        }
        answer = n_str.substring(j);
        return answer;
    }
}