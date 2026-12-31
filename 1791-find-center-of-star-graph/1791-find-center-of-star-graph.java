class Solution {
    public int findCenter(int[][] edges) {
           // Check the first two edges
        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        // Find the common node
        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}