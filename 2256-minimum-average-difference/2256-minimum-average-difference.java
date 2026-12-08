
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;

        for (int x : nums) {
            sum += x;
        }

        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];

            long right = sum - left;

            long avg1 = left / (i + 1);
            long avg2 = 0;

            if (i != n - 1) {
                avg2 = right / (n - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
