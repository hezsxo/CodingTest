class Solution {
    public long[] solution(int x, int n) {
        long[] answer = new long[n];
        answer[0] = x;
        long j = x;
        for(int i = 1; i < answer.length; i++){
            j += x;
            answer[i] = j;
        }
        return answer;
    }
}