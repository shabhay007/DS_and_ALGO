// LeetCode Medium - 2295



// Approach 1 - Map
// T.C. - O(n + m); m = operations.length;
// S.C. - O(n)
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<n; i++){
            map.put(nums[i], i);
        }

        for(int[] ops : operations){
            int key = ops[0];

            if(map.containsKey(key)){
                int idx = map.get(key);
                nums[idx] = ops[1];
                map.remove(key);
                map.put(ops[1], idx);
            }
        }

        return nums;
    }
}