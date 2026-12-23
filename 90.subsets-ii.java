import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        // Sort karo, taaki duplicates ek saath aayein
        Arrays.sort(nums);

        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        // Har state ek subset hai
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            // Duplicate skip: same value ko same level pe dobara mat lo
            // (i > start matlab ye same level ka duplicate hai)
            if (i > start && nums[i] == nums[i - 1]) continue;

            current.add(nums[i]);                    // choose
            backtrack(result, current, nums, i + 1); // explore
            current.remove(current.size() - 1);      // un-choose
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.subsetsWithDup(new int[]{1, 2, 2}));
        // [[], [1], [1, 2], [1, 2, 2], [2], [2, 2]]

        System.out.println(sol.subsetsWithDup(new int[]{0}));
        // [[], [0]]
    }
}