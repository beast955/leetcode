// Title: Find Closest Person
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/find-closest-person/

    public int findClosest(int x,int y,int z){
        int a=Math.abs(x-z);
        int b=Math.abs(y-z);
        if(a<b)
            return 1;
        else if(b<a)
            return 2;
        else
            return 0;
    }
}
