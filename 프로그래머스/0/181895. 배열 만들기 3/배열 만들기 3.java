import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> solution(int[] arr, int[][] intervals) {
        ArrayList<Integer> answer = new ArrayList<>();
        for(int i = 0; i < intervals.length; i++){
            int t = intervals[i][0];
            int n = intervals[i][1] + 1;
            for(int j = t; j < n; j++){
                answer.add(arr[j]);
            }
        }
        return answer;
    }
}