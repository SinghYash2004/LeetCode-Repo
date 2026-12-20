class Solution {
    public int countGoodArrays(int[] nums) {
        int MOD = 1_000_000_007;
        int[] arr = nums;

        long[] dp = new long[102];
        for(int j = 1; j<=arr[0]; j++){
            dp[j] =1;
        }

        for(int i =1; i<arr.length; i++){
            long[] next = new long[102];

            for(int j = 1; j<=arr[i]; j++){
                next[j] = (dp[j-1]+dp[j]+dp[j+1] )%MOD;
            }

            dp = next;
        }

        long ans = 0;
        for(int j=1; j<=100; j++){
            ans = (ans+dp[j])%MOD;
        }

        return (int) ans;
    }
}