package Emergency;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] solution(int[] emergency) {
        int[] sorted = emergency.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < sorted.length; i++) {
            int rank = sorted.length - i;
            map.put(sorted[i], rank);
        }

        return Arrays.stream(emergency)
            .map(n -> map.get(n))
            .toArray();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] arr = s.solution(new int[] {30, 10, 23, 6, 100});
        System.out.println(Arrays.toString(arr));
    }
}
