package makeMaxNumber2;
import java.util.*;

public class Solution {
    public int solution(int[] numbers) {
        Arrays.sort(numbers);
        int max = numbers.length - 1;
        int a1 = numbers[max] * numbers[max - 1];
        int a2 = numbers[0] * numbers[1];

        return (a1 > a2) ? a1 : a2;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int x = solution.solution(new int[]{0, -31, 24, 10, 1, 9});
        System.out.println(x);
    }
}
