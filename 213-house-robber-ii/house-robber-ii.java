class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int[] arr1 = new int[n - 1];
        int[] arr2 = new int[n - 1];

        for(int i=0;i<n-1;i++){
            arr1[i] = nums[i];
        }

        for(int i=1;i<n;i++){
            arr2[i-1] = nums[i];
        }

        return Math.max(rob1(arr1), rob1(arr2));
    }
    public int rob1(int[] nums) {
        if(nums.length==1) return nums[0];
        int dp[]=new int[nums.length];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++)
        {
            dp[i]=Math.max(dp[i-1],nums[i]+dp[i-2]);
        }
        return dp[nums.length-1];
        
    }
    
}
