class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Non-decreasing lengths ending at i
        for(int i = 1; i < n; i++) {
            if(nums[i] >= nums[i-1]) {
                left[i] = left[i-1] + 1;
            }
        }

        // Non-decreasing lengths starting at i
        for(int i = n-2; i >= 0; i--) {
            if(nums[i] <= nums[i+1]) {
                right[i] = right[i+1] + 1;
            }
        }

        int max = 1;

        for(int x : left) {
            max = Math.max(max, x);
        }

        // Try replacing each element
        for(int i = 0; i < n; i++) {

            int prev = (i > 0) ? left[i-1] : 0;
            int next = (i < n-1) ? right[i+1] : 0;

            if(i > 0 && i < n-1 && nums[i-1] > nums[i+1]) {
                max = Math.max(max, Math.max(prev+1, next+1));
            }
            else {
                max = Math.max(max, prev + next + 1);
            }
        }

        return max;
    }
}