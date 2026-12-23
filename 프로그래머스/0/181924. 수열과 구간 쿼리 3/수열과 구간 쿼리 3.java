class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[arr.length];
        for(int i = 0; i < queries.length; i++){
            int n = queries[i][0];
            int t = queries[i][1];
            int tmp = arr[n];
            arr[n] = arr[t];
            arr[t] = tmp;
        }
        for(int i = 0; i < answer.length; i++){
            answer[i] = arr[i];
        }
        return answer;
    }
}