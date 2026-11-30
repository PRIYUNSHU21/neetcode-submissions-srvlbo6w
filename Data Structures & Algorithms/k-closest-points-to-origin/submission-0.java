class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        if(points.length == 0)return new int[0][0];

        int[] dist = new int[points.length];
        int i = 0;

        for(int[] ele : points)
        {
            dist[i++] = (ele[0] * ele[0]) + (ele[1] * ele[1]);
            
        }

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> Integer.compare(a[0],b[0]));

        for(int j = 0; j < dist.length; j++)
        {
            heap.offer(new int[] {dist[j],j});
        }

        int[][] add = new int[k][2];
        int size = 0;

        while(size < k && !heap.isEmpty())
        {
           int index = heap.poll()[1];
           add[size++] = points[index];
        }

        return add;
    }
}
