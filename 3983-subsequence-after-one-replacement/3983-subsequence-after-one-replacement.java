class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        if (n > t.length()) {
            return false;
        }
        int without = 0;
        int with = 0;
        for (int j = 0; j < t.length(); j++) {
            char ch = t.charAt(j);
            // Match without replacement
            if (with < n && s.charAt(with) == ch) {
                with++;
            }
            // Use our one replacement
            if (without < n) {
                with = Math.max(with, without + 1);
            }
            // Match without using replacement
            if (without < n && s.charAt(without) == ch) {
                without++;
            }
            if (with == n) {
                return true;
            }
        }
        return false;
    }
}
