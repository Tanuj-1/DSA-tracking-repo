class Solution {

    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        // Initially, everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean canAccept = true;

            // Check every restriction
            for (int[] r : restrictions) {

                int px = find(r[0]);
                int py = find(r[1]);

                // Will merging u and v violate a restriction?
                if ((pu == px && pv == py) ||
                    (pu == py && pv == px)) {

                    canAccept = false;
                    break;
                }
            }

            // Accept or reject request
            result[i] = canAccept;

            if (canAccept) {
                parent[pu] = pv;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}