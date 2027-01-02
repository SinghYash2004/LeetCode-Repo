class Solution {
    public int maxProduct(int[] nums) {
        long prefProd = 1;
        long suffProd = 1;
        long ans = Long.MIN_VALUE;

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefProd *= nums[i];
            suffProd *= nums[n - 1 - i];

            ans = Math.max(ans, Math.max(prefProd, suffProd));

            if (prefProd == 0) prefProd = 1;
            if (suffProd == 0) suffProd = 1;
        }

        return (int) ans;
    }
}