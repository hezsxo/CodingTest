class Solution {
    public int solution(int n) {
        int answer = 1;
        boolean b = false;
        if(n % 6 == 0){
            answer = n / 6;
        }
        else{
            while(true){
                b = (6 * answer) % n == 0;
                if(b){
                    break;
                }
                else{
                    answer++;
                }
            }
        }
        return answer;
    }
}