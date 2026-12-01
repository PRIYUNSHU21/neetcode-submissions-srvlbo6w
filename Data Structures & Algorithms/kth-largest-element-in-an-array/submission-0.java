class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> heap = new PriorityQueue<>((a,b) -> Integer.compare(b,a));

        for(int i = 0; i < nums.length; i++)
        {
            heap.add(nums[i]);
        }

        int get = 1;

        while(!heap.isEmpty())
        {
            int hehe = heap.poll();
            if( get == k)
            {
                return hehe;
            }
            get++;
        }
        
        return -1;
    }
}
