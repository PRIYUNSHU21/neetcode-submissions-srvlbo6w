class Solution {
    public List<Integer> partitionLabels(String s) {
        
        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray())
        {
            map.put(c, map.getOrDefault(c,0)+1);
        }

        List<Integer> result = new ArrayList<>();
        HashSet<Character> there = new HashSet<>();

        int count = 0;

        for(char k : s.toCharArray())
        {
            map.put(k, map.getOrDefault(k,0)-1);
            count++;

            if(map.get(k) > 0)
            {
                there.add(k);
            }
            else if(map.get(k) == 0)
            {
                there.remove(k);
            }

            if(there.isEmpty())
            {
                result.add(count);
                count = 0;
            }

        }

        return result;
    }
}
