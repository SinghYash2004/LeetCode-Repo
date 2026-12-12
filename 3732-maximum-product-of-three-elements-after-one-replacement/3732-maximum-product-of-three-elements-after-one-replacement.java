class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int left = 0, right = nums.length - 1;
        int num1 = 0;
        int num2 = 0;

        if (Math.abs(nums[left]) >= Math.abs(nums[right])) {
            num1 = nums[left++];
        } else {
            num1 = nums[right--];
        }

        if (Math.abs(nums[left]) >= Math.abs(nums[right])) {
            num2 = nums[left++];
        } else {
            num2 = nums[right--];
        }

        if((num1>0 && num2>0) || (num1<0 && num2<0)){
            return 100000L*num1*num2;
        }else{
            return (-100000L)*num1*num2;
        }

    }
}