class Solution {
     HashMap<Integer, Integer> parent = new HashMap<>();

    int find(int x){
        if(parent.get(x) != x){
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }
    public int minOperations(int[] nums) {
       for(int num:nums){
           parent.put(num, num);
       }

        int count = 0;
        int i = 0, j = nums.length-1;

        while(i<j){
            int x = find(nums[i]);
            int y = find(nums[j]);

            if(x!=y){
                parent.put(x,y);
                count++;
            }

            i++;
            j--;
        }

        return count;
        
    }
}