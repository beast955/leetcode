// Title: First Unique Character in a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/first-unique-character-in-a-string/

        for(int j=0;j<s.length();j++){
            char c=s.charAt(j);
            if(m.get(c)==1){
            }
                return j;
        }
            m.put(c,m.getOrDefault(c,0)+1);
            char c=s.charAt(i);
        for(int i=0;i<s.length();i++){
        HashMap<Character,Integer> m=new HashMap<>();
    public int firstUniqChar(String s) {
class Solution {
