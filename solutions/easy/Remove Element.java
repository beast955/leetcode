// Title: Remove Element
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/remove-element/

class Solution {
    public int removeElement(int[] nums, int val) {
        int n=nums.length;
        int k=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=val){
                k=k+1;
            }
        }
        return k;
    }
                nums[k]=nums[i];
