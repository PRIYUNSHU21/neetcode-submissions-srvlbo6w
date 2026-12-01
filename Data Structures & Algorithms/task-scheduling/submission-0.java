class Solution {

    public int leastInterval(char[] tasks, int n) {

        // Handle base cases for empty or single-task inputs
        if (tasks.length == 0) return 0;
        if (tasks.length == 1) return 1;

        // Track remaining frequency of each task and count distinct tasks left
        int[] map = new int[27];
        int req = 0;

        for (int i = 0; i < tasks.length; i++) {
            if (map[tasks[i] - 'A'] == 0) req++;
            map[tasks[i] - 'A'] += 1;
        }

        // Max-heap storing available tasks ordered by highest remaining frequency: {count, charIndex}
        PriorityQueue<int[]> keeper = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i < map.length; i++) {
            if (map[i] != 0) {
                keeper.offer(new int[]{map[i], i});
            }
        }

        // Fixed-capacity FIFO sliding window of size n to enforce task cooldowns
        Queue<int[]> holder = new LinkedList<>();
        int cycle = 0;

        // Simulate CPU execution cycle by cycle until all distinct tasks are completed
        while (req > 0) {
            int[] e = null;

            // Execute the most frequent available task if one is ready
            if (!keeper.isEmpty()) {
                e = keeper.poll();
                e[0]--;
                if (--map[e[1]] <= 0) req--;
            }

            // Release the oldest element from the cooldown window once n cycles have elapsed
            if (holder.size() == n && n > 0) {
                int[] f = holder.poll();
                if (f[1] != -1) keeper.offer(f);
            }

            // Advance the cooldown window by inserting either the cooling task or an idle/empty slot
            if (n > 0) {
                if (e != null && e[0] > 0) {
                    holder.offer(e);
                } else {
                    holder.offer(new int[]{27, -1});
                }
            } else if (e != null && e[0] > 0) {
                keeper.offer(e);
            }

            cycle++;
        }
        return cycle;
    }
}
