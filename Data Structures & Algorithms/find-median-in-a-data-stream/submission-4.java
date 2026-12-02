class MedianFinder {

    private PriorityQueue<Integer> left;
    private PriorityQueue<Integer> right;

    public MedianFinder() {
        
        right = new PriorityQueue<>();
        left = new PriorityQueue<>((a,b) -> Integer.compare(b,a));
    }
    
    public void addNum(int num) {

        if(left.isEmpty())left.add(num);
        else
        {
            if(num > left.peek())
            {
                right.add(num);
                if(left.size() - right.size() < 0)
                {
                    left.add(right.poll());
                }
            }
            else if(num <= left.peek())
            {
                left.add(num);
                if(left.size() - right.size() > 1)
                {
                    right.add(left.poll());
                }
            }
        }
        
    }

    //In the find median i was earlier doing the poll op..which pulls the data out of the data structure causing destructive read
    // Use peek to get the element and maintain the arrangement for the stream to work
    
    public double findMedian() {

        if(left.size() == right.size())
        {
            double result = (left.peek() + right.peek())/2.0;
            return result;
        }
        else
        {
            double result = left.peek();
            return result;
        }
        
    }
}
