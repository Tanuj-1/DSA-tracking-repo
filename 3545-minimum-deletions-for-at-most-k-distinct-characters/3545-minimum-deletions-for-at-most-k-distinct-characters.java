
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int ans = 0;

        // Remove the least frequent characters
        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }
}
