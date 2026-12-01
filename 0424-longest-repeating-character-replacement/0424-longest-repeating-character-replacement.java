class Solution {
    public int characterReplacement(String s, int k) {
        int[] freqs = new int[26];
        int maxLen = 0;
        int maxFreq = 0;
        int i = 0;

        for (int j = 0; j < s.length(); j++) {
            freqs[s.charAt(j) - 'A']++;
            maxFreq = Math.max(maxFreq, freqs[s.charAt(j) - 'A']);
            int changes = j - i + 1 - maxFreq;

            if (changes > k) {
                freqs[s.charAt(i) - 'A']--;
                i++;
            }

            maxLen = Math.max(maxLen, j - i + 1);
        }

        return maxLen;
    }
}