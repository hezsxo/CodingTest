import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> solution(int n) {
        ArrayList<Integer> answer = new ArrayList<>();
        answer.add(n);
        int num = n;
        while(num != 1){
            if(num % 2 == 0){
            num = num / 2;
            answer.add(num);
            }
            else if(num % 2 != 0){
                num = 3 * num + 1;
                answer.add(num);
            }
        }
        
        return answer;
    }
}