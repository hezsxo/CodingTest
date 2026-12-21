import java.util.ArrayList;

class Solution {
    public String solution(String my_string, int[] indices) {
        String answer = "";
        ArrayList<String> arr = new ArrayList<>();
        for(int i = 0; i < my_string.length(); i++){
            char c = my_string.charAt(i);
            String s = String.valueOf(c);
            arr.add(s);
        }
        for(int i = 0; i < arr.size(); i++){
            boolean b = false;
            for(int j = 0; j < indices.length; j++){
                if(i == indices[j]){
                    b = true;
                    break;
                }
            }
            if(b == false){
                answer += arr.get(i);
            }
        }
        return answer;
    }
}