import java.util.*;

class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();

        // Total 2^n numbers hain
        int total = 1 << n;

        for (int i = 0; i < total; i++) {
            // Gray code ka formula: i XOR (i shifted right by 1)
            result.add(i ^ (i >> 1));
        }

        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.grayCode(2)); // [0, 1, 3, 2]
        System.out.println(sol.grayCode(1)); // [0, 1]
        System.out.println(sol.grayCode(0)); // [0]
    }
}