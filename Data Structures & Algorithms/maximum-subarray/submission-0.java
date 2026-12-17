class Solution {
    public int maxSubArray(int[] nums) {

        int global_best = Integer.MIN_VALUE;
        int cur_best = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0; i < nums.length; i++)
        {
            sum = sum + nums[i];

            cur_best = Math.max(sum, nums[i]);

            sum = cur_best;

            global_best = Math.max(global_best, cur_best);
        }

        cur_best = Integer.MIN_VALUE;
        sum = 0;

         for(int i = nums.length -1; i > 0; i--)
        {
            sum = sum + nums[i];

            cur_best = Math.max(sum, nums[i]);

            sum = cur_best;

            global_best = Math.max(global_best, cur_best);
        }

        return global_best;

        
    }
}
