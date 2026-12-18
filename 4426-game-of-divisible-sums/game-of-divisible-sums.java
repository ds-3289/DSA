class Solution {
    public long maxDifference(int[] nums) {
        int n = nums.length;

        long[] alice = new long[n + 2];
        long[] bob = new long[n + 2];

        for (int i = n - 1; i >= 0; i--) {
            long sum1 = nums[i];

            long a1 = sum1 + (sum1 % 3 == 0 ? bob[i + 1] : alice[i + 1]);
            long b1 = -sum1 + (sum1 % 3 == 0 ? alice[i + 1] : bob[i + 1]);

            alice[i] = a1;
            bob[i] = b1;

            if (i + 1 < n) {
                long sum2 = (long) nums[i] + nums[i + 1];

                long a2 = sum2 + (sum2 % 3 == 0 ? bob[i + 2] : alice[i + 2]);
                long b2 = -sum2 + (sum2 % 3 == 0 ? alice[i + 2] : bob[i + 2]);

                alice[i] = Math.max(alice[i], a2);
                bob[i] = Math.min(bob[i], b2);
            }
        }

        return alice[0];
    }
}