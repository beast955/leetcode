// Title: Length of Last Word
            // Difficulty: Easy
            // Language: Python
            // Link: https://leetcode.com/problems/length-of-last-word/

class Solution(object):
    def lengthOfLastWord(self, s):
        c=s.split()
        f=len(c)
        d=c[f-1]
        k=len(d)
        return k
