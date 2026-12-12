import java.util.*;

class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;

        int cols = matrix[0].length;
        int[] heights = new int[cols];   // har column ki current height
        int maxArea = 0;

        for (char[] row : matrix) {
            // Is row tak har column mein kitni lagatar '1' hai
            for (int j = 0; j < cols; j++) {
                heights[j] = (row[j] == '1') ? heights[j] + 1 : 0;
            }
            // Is row ko histogram maan ke sabse bada rectangle nikalo
            maxArea = Math.max(maxArea, largestArea(heights));
        }

        return maxArea;
    }

    // #84 wala monotonic stack logic
    private int largestArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int best = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && curr < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                best = Math.max(best, h * (i - left - 1));
            }
            stack.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        char[][] m1 = {
            {'1','0','1','0','0'},
            {'1','0','1','1','1'},
            {'1','1','1','1','1'},
            {'1','0','0','1','0'}};
        System.out.println(sol.maximalRectangle(m1));                     // 6

        System.out.println(sol.maximalRectangle(new char[][]{{'0'}}));    // 0
        System.out.println(sol.maximalRectangle(new char[][]{{'1'}}));    // 1
    }
}