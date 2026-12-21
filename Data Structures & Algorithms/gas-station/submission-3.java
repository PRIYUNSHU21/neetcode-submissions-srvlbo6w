class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int tank = 0;
        int start = 0;
        int count = 0;
        int tracker = 0;
        int i = 0;

        while (count < n) {
            if (tracker == n) {
                return start;
            }

            tank += gas[i];

            if (tank - cost[i] < 0) {
                count += tracker + 1; // MUST be tracker + 1, not count++
                tank = 0;
                tracker = 0;
                i = (i + 1) % n;
                start = i;
            } else {
                tank -= cost[i];
                tracker++;
                i = (i + 1) % n;
            }
        }

        return -1;
    }
}
