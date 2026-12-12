// Title: Intersection of Two Arrays
            // Difficulty: Easy
            // Language: Python
            // Link: https://leetcode.com/problems/intersection-of-two-arrays/

class Solution(object):
    def intersection(self, nums1, nums2):
        s=set(nums1)
        v=set(nums2)
        z=s.intersection(v)
        f=list(z)
        return f
        
