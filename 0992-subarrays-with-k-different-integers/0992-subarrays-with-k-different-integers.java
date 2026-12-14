class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return subarraysWithLessthanOrEqualsToKDistinct(nums, k) - subarraysWithLessthanOrEqualsToKDistinct(nums, k - 1);
    }

    private int subarraysWithLessthanOrEqualsToKDistinct(int[] nums, int k) {
        int res = 0;
        int l = 0, r = 0;
        Map<Integer, Integer> map = new HashMap<>();

        while (r < nums.length) {
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (map.size() > k) {
                map.put(nums[l], map.getOrDefault(nums[l], 0) - 1);

                if ((map.get(nums[l]) == 0)) {
                    map.remove(nums[l]);
                }

                l++;
            }

            res += r - l + 1;
            r++;
        }

        return res;
    }
}