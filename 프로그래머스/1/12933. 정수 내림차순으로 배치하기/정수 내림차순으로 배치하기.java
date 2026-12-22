import java.util.Comparator;
import java.util.Arrays;
import java.util.ArrayList;

class Solution {
    public long solution(long n) {
        long answer = 0;
        String s = String.valueOf(n);
        ArrayList<String> arr = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            String r = String.valueOf(c);
            arr.add(r);
        }
        arr.sort(Comparator.reverseOrder());
        String t = "";
        for(String i:arr){
            t += i;
        }
        answer = Long.parseLong(t);
        return answer;
    }
}