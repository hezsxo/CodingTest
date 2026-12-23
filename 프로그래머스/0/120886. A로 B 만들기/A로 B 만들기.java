import java.util.Arrays;

class Solution {
    public int solution(String before, String after) {
        int answer = 0;
        String[] s = new String[before.length()];
        String[] t = new String[after.length()];
        String str = "";
        String sr = "";
        
        for(int i = 0; i < before.length(); i++){
            char c = before.charAt(i);
            String st = String.valueOf(c);
            s[i] = st;
        }
        Arrays.sort(s);
        for(int i = 0; i < after.length(); i++){
            char c = after.charAt(i);
            String st = String.valueOf(c);
            t[i] = st;
        }
        Arrays.sort(t);
        for(int i = 0; i < after.length(); i++){
            str += s[i];
            sr += t[i];
        }
        if(str.equals(sr)){
            answer = 1;
        }
        return answer;
    }
}