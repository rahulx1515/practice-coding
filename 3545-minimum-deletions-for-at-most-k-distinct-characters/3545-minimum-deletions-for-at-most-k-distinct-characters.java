import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinct++;
            }
            freq[c - 'a']++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int toRemove = distinct - k;
        int deletions = 0;

        for (int f : freq) {
            if (f > 0 && toRemove > 0) {
                deletions += f;
                toRemove--;
            }
        }

        return deletions;
    }
}