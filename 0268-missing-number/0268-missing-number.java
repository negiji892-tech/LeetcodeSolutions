class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        long totSum = (long)n * (n + 1) / 2;
        int sum = 0;
        for(int i : nums){
            sum = sum + i;
        }  
        long missingNum = totSum - sum;
        
        return (int)missingNum;        
    }
    
} 