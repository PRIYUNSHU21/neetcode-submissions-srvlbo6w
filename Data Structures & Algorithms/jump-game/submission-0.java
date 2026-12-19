class Solution {
    public boolean canJump(int[] nums) {

        //so what are we doing is we start from tail
        //we keep a count that tracks the steps needed to get to current goal
        //if nums[i] satisfies the count then we make nums[i] the goal and reset count to 0
        //at the end of the run if goal is 0th index return true else return false

        int count = 1;
        int goal = nums.length -1;

        for(int i = nums.length - 2; i >= 0 ; i--)
        {
            if(nums[i] >= count)
            {
                goal = i;
                count = 1;
            }
            else
            {
                count++;
            }
        }

        if(goal == 0)return true;
        else return false;
        
    }
}
