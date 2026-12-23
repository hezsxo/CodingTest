import java.util.StringTokenizer;

class Solution {
    public int solution(String my_string) {
        int answer = 0;
        StringTokenizer st = new StringTokenizer(my_string, " ");
        answer = Integer.parseInt(st.nextToken());
        while(st.hasMoreTokens()){
            String p = st.nextToken();
            int num2 = Integer.parseInt(st.nextToken());
            switch(p){
                case "+" : answer += num2; break;
                case "-" : answer -= num2; break;
                case "*" : answer *= num2; break;
                case "/" : answer /= num2; break;
                case "%" : answer %= num2; break;
            }
        }
        
        return answer;
    }
}