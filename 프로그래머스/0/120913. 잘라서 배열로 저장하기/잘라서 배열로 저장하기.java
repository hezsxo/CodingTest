class Solution {
    public String[] solution(String my_str, int n) {
        String[] answer = new String[(my_str.length() + n - 1) / n];
        int num = 0;
        for(int i = 0; i < my_str.length(); i += n){
            answer[num] = my_str.substring(i, Math.min(i + n, my_str.length()));
            num++;
        }
        return answer;
    }
}