class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        if (hand.length % groupSize != 0) return false;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int n : hand)
        {
            map.put(n, map.getOrDefault(n,0)+1);
        }

        Arrays.sort(hand);

        for(int k : hand)
        {
            if(map.get(k) > 0)
            {
                map.put(k,map.get(k) -1);
                for(int i = 1; i < groupSize; i++)
                {
                    if(map.getOrDefault(k + i, 0) > 0)
                    {
                        map.put(k+i,map.get(k + i) -1);
                    }
                    else return false;
                }
            }
        }

        return true;
        
    }
}
