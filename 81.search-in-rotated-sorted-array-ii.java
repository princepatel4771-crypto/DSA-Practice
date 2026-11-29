

class Solution {
    public boolean search(int[] nums, int target) {
        
        int left = 0, right = nums.length - 1;
        
        while(left <= right) {
            int mid = left + (right - left) / 2;
            
            if(nums[mid] == target) return true;
            
            // Duplicates ka case: left, mid, right teeno same hain
            // Ab pata nahi ki sorted half kaunsa hai, to dono side se shrink karo
            if(nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            }
            // Left half sorted hai
            else if(nums[left] <= nums[mid]) {
                if(nums[left] <= target && target < nums[mid])
                    right = mid - 1;      // target left half mein hai
                else
                    left = mid + 1;       // target right half mein hai
            }
            // Right half sorted hai
            else {
                if(nums[mid] < target && target <= nums[right])
                    left = mid + 1;       // target right half mein hai
                else
                    right = mid - 1;      // target left half mein hai
            }
        }
        
        return false;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        System.out.println(sol.search(new int[]{2,5,6,0,0,1,2}, 0)); // true
        System.out.println(sol.search(new int[]{2,5,6,0,0,1,2}, 3)); // false
        System.out.println(sol.search(new int[]{1,0,1,1,1}, 0));     // true
    }
}


