package rightTriangle;

import java.io.*;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        Integer times = Integer.parseInt(br.readLine());

        for (int time = 1; time <= times; time++) {
            int idx = 0;
            while (idx < time) {
                System.out.print("*");
                idx++;
            }
            System.out.println();
        }
    }
}