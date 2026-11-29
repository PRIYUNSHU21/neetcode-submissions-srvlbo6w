class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());

        for(int stone : stones)
        {
            heap.add(stone);
        }

        while(heap.size() > 1)
        {
            int x = heap.poll();
            int y = heap.poll();

            if( x != y)heap.offer(x - y);
        }

        if(heap.isEmpty())return 0;

        return heap.poll();
        
    }
}
