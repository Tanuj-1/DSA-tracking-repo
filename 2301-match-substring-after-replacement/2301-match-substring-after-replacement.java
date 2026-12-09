class Solution {
    public boolean matchReplacement(
        String s,
        String sub,
        char[][] mappings
    ) {
        // Step 1: Create mapping array
        boolean[][] map = new boolean[128][128];

        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }
        int n = s.length();
        int m = sub.length();

        // Step 2: Check every possible starting index
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            // Step 3: Compare characters
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (sChar != subChar &&
                    !map[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            // Step 4: If all characters match
            if (match) {
                return true;
            }
        }
        return false;
    }
}
