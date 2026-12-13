class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Long> map = new HashMap<>();

        long ans = 0;

        for(int j = 0; j<nums.length; j++){
            if(j-d>=0){
                int sum = digitSum(nums[j-d]);
                map.put(sum, map.getOrDefault(sum, 0L)+1);
            }

            int currSum = digitSum(nums[j]);
            ans += map.getOrDefault(currSum, 0L);
        }

        return ans;
    }
    private int digitSum(int n){
        n = Math.abs(n);
        int sum = 0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }

        return sum;
    }
}