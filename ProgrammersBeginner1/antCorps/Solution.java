package antCorps;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    public int solution (int hp) {
        int[] arr = new int[] {5, 3, 1};
        int ans = 0;

        for (int a : arr) {
            ans += hp / a;
            hp = hp % a;
        }
        return ans;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Solution c = new Solution();
        int n = Integer.parseInt(br.readLine().trim());
        System.out.println(c.solution(n));
    }
}
