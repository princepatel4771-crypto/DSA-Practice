class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        // Peeche se bharo: nums1 ka sabse bada element sabse end mein jaayega
        int i = m - 1;          // nums1 ke valid part ka aakhri index
        int j = n - 1;          // nums2 ka aakhri index
        int k = m + n - 1;      // nums1 mein likhne ki position (end se)

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        // nums2 ke bache hue elements copy karo (nums1 ke bache hue hisse already sahi hain)
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] a = {1, 2, 3, 0, 0, 0};
        sol.merge(a, 3, new int[]{2, 5, 6}, 3);
        System.out.println(java.util.Arrays.toString(a));   // [1, 2, 2, 3, 5, 6]

        int[] b = {1};
        sol.merge(b, 1, new int[]{}, 0);
        System.out.println(java.util.Arrays.toString(b));   // [1]

        int[] c = {0};
        sol.merge(c, 0, new int[]{1}, 1);
        System.out.println(java.util.Arrays.toString(c));   // [1]
    }
}