import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public ArrayList<Integer> solution(long n) {
        ArrayList<Integer> answer = new ArrayList<>();
        ArrayList<String> stri = new ArrayList<>();
        String str = String.valueOf(n);
        for(int i = str.length() - 1; i >= 0; i--){
            char c = str.charAt(i);
            String s = String.valueOf(c);
            stri.add(s);
        }
        for(String r:stri){
            int i = Integer.parseInt(r);
            answer.add(i);
        }
        return answer;
    }
}