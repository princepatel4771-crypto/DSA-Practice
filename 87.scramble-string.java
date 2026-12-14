import java.util.*;

class Solution {
    // Memoization: same (s1, s2) pair dobara calculate na ho
    private Map<String, Boolean> memo = new HashMap<>();

    public boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) return true;
        if (s1.length() != s2.length()) return false;

        // Dono strings ke characters same hone chahiye, warna scramble possible nahi
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (!Arrays.equals(a, b)) return false;

        String key = s1 + " " + s2;
        if (memo.containsKey(key)) return memo.get(key);

        int n = s1.length();
        for (int i = 1; i < n; i++) {
            // Case 1: bina swap ke (left-left, right-right)
            if (isScramble(s1.substring(0, i), s2.substring(0, i))
                && isScramble(s1.substring(i), s2.substring(i))) {
                memo.put(key, true);
                return true;
            }
            // Case 2: swap karke (left-right, right-left)
            if (isScramble(s1.substring(0, i), s2.substring(n - i))
                && isScramble(s1.substring(i), s2.substring(0, n - i))) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.isScramble("great", "rgeat")); // true
        System.out.println(sol.isScramble("abcde", "caebd")); // false
        System.out.println(sol.isScramble("a", "a"));         // true
    }
}