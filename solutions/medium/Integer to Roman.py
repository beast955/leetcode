// Title: Integer to Roman
            // Difficulty: Medium
            // Language: Python
            // Link: https://leetcode.com/problems/integer-to-roman/

                   "XL", "X", "IX", "V", "IV", "I"]
        result = ""
        for i in range(len(values)):
            while num >= values[i]:
                num = num - values[i]
                result = result + symbols[i]
        return result

