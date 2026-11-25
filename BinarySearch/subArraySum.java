class subArraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int smallestLen = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int requiredSum = target + prefix[i];
            int bound = lowerBound(prefix, requiredSum);

            if (bound <= n) {
                smallestLen = Math.min(smallestLen, bound - i);
            }
        }

        if (smallestLen == Integer.MAX_VALUE) {
            return 0;
        } else {
            return smallestLen;
        }
    }

    private int lowerBound(int[] prefix, int requiredSum) {
        int left = 0;
        int right = prefix.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] >= requiredSum) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
