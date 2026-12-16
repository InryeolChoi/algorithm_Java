package StringInString;

public class Solution {
    public int solution(String str1, String str2) {
        if (str1.indexOf(str2) == -1)
            return 2;
        else
            return 1;
    }
}
