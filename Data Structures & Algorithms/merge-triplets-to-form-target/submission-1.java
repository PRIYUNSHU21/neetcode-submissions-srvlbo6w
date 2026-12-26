class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {

        boolean f1 = false;
        boolean f2 = false;
        boolean f3 = false;

        for(int[] part : triplets)
        {
            if(part[0] > target[0] || part[1] > target[1] || part[2] > target[2]) continue;

            if(part[0] == target[0])f1 = true;
            if(part[1] == target[1])f2 = true;
            if(part[2] == target[2])f3 = true;
        }

        return f1 && f2 && f3;
        
    }
}
