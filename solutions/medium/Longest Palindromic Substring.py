// Title: Longest Palindromic Substring
            // Difficulty: Medium
            // Language: Python
            // Link: https://leetcode.com/problems/longest-palindromic-substring/

            r=i+1
            while l>=0 and r<len(s) and s[l]==s[r]:
                if r-l+1>len(result):
                    result=s[l:r+1]
                l-=1
                r+=1
        return result
