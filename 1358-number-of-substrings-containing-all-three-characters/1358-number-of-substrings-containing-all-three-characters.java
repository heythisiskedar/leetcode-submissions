class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] count = new int[3];
        int res = 0;

        int l = 0;
        for (int r = 0; r < n; r++) {
            count[s.charAt(r) - 'a'] += 1;

            while (count[0] > 0 && count[1] > 0 && count[2] > 0) {
                res += n - r;
                count[s.charAt(l) - 'a'] -= 1;
                l++;
            }
        }

        return res;
    }
}