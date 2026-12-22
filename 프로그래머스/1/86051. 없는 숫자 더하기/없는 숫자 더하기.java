class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        for(int i = 0; i < 10; i++){
            boolean b = false;
            for(int j = 0; j < numbers.length; j++){
                if(numbers[j] == i){
                    b = true;
                }
            }
            if(b == false){
                answer += i;
            }
        }
        return answer;
    }
}