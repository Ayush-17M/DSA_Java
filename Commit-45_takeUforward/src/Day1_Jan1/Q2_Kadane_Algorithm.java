package Day1_Jan1;

public class Q2_Kadane_Algorithm {

    class Solution {
        public int maxSubArray(int[] nums) {
            int n = nums.length;

            int max = Integer.MIN_VALUE;
            int sum = 0;

            int j = 0;
            int i = 0;
            while(i < n) {
                max = Math.max(max, nums[i] + sum);
                sum += nums[i];

                while(sum < 0 && j < n) {
                    sum -= nums[j++];

                }
                i++;
            }
            return max;
        }
    }
}
