package findMultipleOfN;

import java.io.*;
import java.util.*;

public class Solution {
    public int[] solution (int n, int[] numlist) {
        return Arrays.stream(numlist)
            .filter(x -> x % n == 0)
            .toArray();
    }

    public static void main(String[] args) throws IOException {
        Solution solution = new Solution();
        int[] arr = solution
            .solution(12, new int[] {2, 100, 120, 600, 12, 12});

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        bw.write(Arrays.toString(arr));
        bw.close();
    }
}
