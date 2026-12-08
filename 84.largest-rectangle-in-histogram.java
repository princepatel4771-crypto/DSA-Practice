import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {
        
        // Stack mein index rakhenge, jinki heights badhti hui order mein hon
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        int n = heights.length;
        
        // Ek extra bar (height 0) end mein, taaki stack khaali ho jaye
        for(int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            
            // Jab current bar chhota ho, to stack ke bade bars ka area nikalo
            while(!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                
                // Left boundary: stack ka naya top (ya -1 agar khaali hai)
                int leftIndex = stack.isEmpty() ? -1 : stack.peek();
                int width = i - leftIndex - 1;
                
                maxArea = Math.max(maxArea, height * width);
            }
            
            stack.push(i);
        }
        
        return maxArea;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        System.out.println(sol.largestRectangleArea(new int[]{2,1,5,6,2,3})); // 10
        System.out.println(sol.largestRectangleArea(new int[]{2,4}));         // 4
    }
}