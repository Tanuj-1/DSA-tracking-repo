class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Store input midway as required
        int[][] xovrendali = edges;

        // prereq[i] stores all nodes that must come before i
        int[] prereq = new int[n];

        for (int[] edge : xovrendali) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }
        int total = 1 << n;
        // dp[mask] = maximum profit for selected nodes
        int[] dp = new int[total];

        Arrays.fill(dp, -1);
        dp[0] = 0;
        // Iterate through all possible subsets
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }
            // Number of nodes already processed
            int position = Integer.bitCount(mask) + 1;

            // Try selecting the next node
            for (int i = 0; i < n; i++) {

                // Skip already selected nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                // Check whether all prerequisites are selected
                if ((mask & prereq[i]) == prereq[i]) {
                    int newMask = mask | (1 << i);
                    int profit = dp[mask] + score[i] * position;
                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }
        return dp[total - 1];
    }
}
