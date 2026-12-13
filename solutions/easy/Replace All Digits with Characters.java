// Title: Replace All Digits with Characters
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/replace-all-digits-with-characters/

    public String replaceDigits(String s) {
        char[] a=s.toCharArray();
        for(int i=1;i<a.length;i+=2){
            int n=a[i]-'0';
            a[i]=(char)(a[i-1]+n);
        }
        return new String(a);
    }
}
class Solution {
