package RockScissorPaper;

public class Solution {
    public String solution(String rsp) {
        String answer = "";
        for (String s : rsp.split("")) {
            if (s.equals("0")) {
                answer += "5";
            }
            else if (s.equals("2")) {
                answer += "0";
            }
            else if (s.equals("5")) {
                answer += "2";
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.solution("205"));
    }
}
