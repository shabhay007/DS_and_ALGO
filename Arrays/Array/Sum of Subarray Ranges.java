// LeetCode Medium - 2104



// Approach 1 - Brute Force
// T.C. - O(n^2)
// S.C. - O(1)
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long result = 0;

        for(int i = 0; i<n; i++){
            long max = nums[i];
            long min = nums[i];

            for(int j = i; j<n; j++){
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                result += max - min;
            }
        }

        return result;
    }
}