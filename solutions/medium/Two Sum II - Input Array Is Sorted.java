// Title: Two Sum II - Input Array Is Sorted
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/two-sum-ii---input-array-is-sorted/

            if (indexByValue.containsKey(complement)) {
            int complement = target - nums[i];
                return new int[]{indexByValue.get(complement), i+1};
            }
            indexByValue.put(nums[i], i+1);
        }
        for (int i = 0; i < nums.length; i++) {

        Map<Integer, Integer> indexByValue = new HashMap<>();
    public int[] twoSum(int[] nums, int target) {
class Solution {

