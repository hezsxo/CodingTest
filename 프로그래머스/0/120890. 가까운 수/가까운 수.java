class Solution {
    public int solution(int[] array, int n) {
        int answer = array[0];
        for(int i = 0; i < array.length; i++){
            int num = Math.abs(array[i] - n);
            int dis = Math.abs(answer - n);
            if(num < dis || num == dis && array[i] < answer){
                    answer = array[i];
            }
            
        }
        return answer;
    }
}