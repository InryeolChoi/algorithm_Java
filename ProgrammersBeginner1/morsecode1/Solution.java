package morsecode1;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Solution {
    public String solution(String letter) throws IOException {
        String[] morse = {".-","-...","-.-.","-..",".","..-.",
            "--.","....","..",".---","-.-",".-..","--","-.",
            "---",".--.","--.-",".-.","...","-","..-","...-",
            ".--","-..-","-.--","--.."};

        Map<String, Character> map = new HashMap<String, Character>();
        for (int i = 0; i < morse.length; i++) {
            map.put(morse[i], (char) ('a' + i));
        }

        String ans = "";
        for (String s : letter.split(" ")) {
            ans += map.get(s);
        }
        return ans;
    }

    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        Solution s = new Solution();
        String str = s.solution(".... . .-.. .-.. ---");
        bw.write(str);
        bw.newLine();
    }
}
