// Title: Find All Numbers Disappeared in an Array
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

            s.add(nums[i]);
        }
        for(int j=1;j<=nums.length;j++){
            if(!s.contains(j)){
                ans.add(j);
            }
        }
        return ans;
    }
}
