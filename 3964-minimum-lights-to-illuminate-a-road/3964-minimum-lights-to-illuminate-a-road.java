
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark the ranges covered by existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate coverage and greedily install bulbs
        int coverage = 0;
        int nextCovered = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            // Position is dark and not covered by a new bulb
            if (coverage == 0 && i >= nextCovered) {
                ans++;

                // Place a new bulb at i + 1
                // It covers positions i, i+1, i+2
                nextCovered = i + 3;
            }
        }

        return ans;
    }
}
