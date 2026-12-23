class Solution {
    public int numDecodings(String s) {

        // Agar string "0" se shuru ho, ya khaali ho, to koi tareeka nahi
        if (s.isEmpty() || s.charAt(0) == '0') return 0;

        // dp[i] = pehle i characters ko decode karne ke tareeke
        int prev2 = 1;   // dp[0]: khaali string ka ek tareeka
        int prev1 = 1;   // dp[1]: pehla character valid hai (kyunki '0' pe pehle hi return ho gaya)

        for (int i = 2; i <= s.length(); i++) {
            int curr = 0;

            // Single digit wala decode: s[i-1] 1 se 9 ho
            if (s.charAt(i - 1) != '0') {
                curr += prev1;
            }

            // Two digit wala decode: s[i-2..i-1] 10 se 26 ke beech ho
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                curr += prev2;
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.numDecodings("12"));    // 2  (AB, L)
        System.out.println(sol.numDecodings("226"));   // 3  (BZ, VF, BBF)
        System.out.println(sol.numDecodings("06"));    // 0
    }
}