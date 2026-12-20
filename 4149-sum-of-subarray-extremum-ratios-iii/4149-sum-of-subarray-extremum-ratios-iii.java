class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int n = nums.length;

        int[] arr = nums;

        int count = 1;

        for(int i = 1; i<n; i++){
            if(arr[i] == arr[i-1]){
                count++;
            }else{
                ans+=(long) count*(count+1)/2;
                count = 1;
            }
        }

        ans+=(long) count*(count+1)/2;
        return ans;
    }
}