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
