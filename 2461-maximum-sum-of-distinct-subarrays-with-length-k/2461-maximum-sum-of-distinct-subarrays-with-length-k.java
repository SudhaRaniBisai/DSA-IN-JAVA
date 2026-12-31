class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
          HashMap<Integer, Integer> map = new HashMap<>();

        long window = 0;
        long maxSum = 0;

        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            window += nums[right];

            map.put(nums[right],
                map.getOrDefault(nums[right], 0) + 1);

            // Maintain window size k
            if (right - left + 1 > k) {

                window -= nums[left];

                map.put(nums[left], map.get(nums[left]) - 1);

                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }

                left++;
            }

            // Check distinct elements
            if (right - left + 1 == k && map.size() == k) {
                maxSum = Math.max(maxSum, window);
            }
        }

        return maxSum;
    }
}