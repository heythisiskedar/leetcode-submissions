class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return countAtMost(nums, goal) - countAtMost(nums, goal - 1);
    }

    private int countAtMost(int[] nums, int limit) {
        if (limit < 0) {
            return 0;
        }

        int count = 0;
        int left = 0;
        int curSum = 0;

        for (int right = 0; right < nums.length; right++) {
            curSum += nums[right];

            while (curSum > limit) {
                curSum -= nums[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}