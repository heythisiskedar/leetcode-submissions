class Solution {
    public String minWindow(String s, String t) {
        int requiredCount = t.length();
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        Map<Character, Integer> tFreq = new HashMap<>();
        for (char ch : t.toCharArray()) {
            tFreq.put(ch, tFreq.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int right = 0;
        while (right < s.length()) {
            if (tFreq.containsKey(s.charAt(right))) {
                if (tFreq.get(s.charAt(right)) > 0) {
                    requiredCount--;
                }

                tFreq.put(s.charAt(right), tFreq.get(s.charAt(right)) - 1);
            }

            while (requiredCount == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }

                if (tFreq.containsKey(s.charAt(left))) {
                    tFreq.put(s.charAt(left), tFreq.get(s.charAt(left)) + 1);

                    if (tFreq.get(s.charAt(left)) > 0) {
                        requiredCount++;
                    }
                }
                left++;
            }
            right++;
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}