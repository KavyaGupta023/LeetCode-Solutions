
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long suffix = 0;
        long prefix = 0;

        for (int num : nums) {
            suffix += num;
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            prefix += nums[i];

            suffix -= nums[i];

            long leftAvg = prefix / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = suffix / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
