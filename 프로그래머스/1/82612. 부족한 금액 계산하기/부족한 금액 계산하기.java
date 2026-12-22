class Solution {
    public long solution(int price, int money, int count) {
        long answer = 0;
        long p = 0;
        for(int i = 1; i <= count; i++){
            p += price * i;
        }
        if(p > money){
            answer = p - money;
        }
        else{
            answer = 0;
        }
        
        return answer;
    }
}