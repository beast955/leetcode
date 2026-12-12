// Title: Top K Frequent Elements
            // Difficulty: Medium
            // Language: Python
            // Link: https://leetcode.com/problems/top-k-frequent-elements/

class Solution(object):
    def topKFrequent(self,nums,k):
        m={}
        for n in nums:
            m[n]=m.get(n,0)+1
        return sorted(m,key=m.get,reverse=True)[:k]
