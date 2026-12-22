import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public String solution(String s) {
        String answer = "";
        ArrayList<Character> ch = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            ch.add(c);
        }
        ch.sort(Comparator.reverseOrder());
        for(char c:ch){
            String st = String.valueOf(c);
            answer += st;
        }
        return answer;
    }
}