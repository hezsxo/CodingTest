class Solution {
    public long solution(long n) {
        long answer = 0;
        long num = (long)Math.sqrt(n);
        boolean b = num * num == n;
        if(b == true){
            answer = (long)Math.pow((num + 1), 2);
        }
        else{
            answer = -1;
        }
        return answer;
    }
}