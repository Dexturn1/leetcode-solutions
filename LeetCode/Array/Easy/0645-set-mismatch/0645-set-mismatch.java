class Solution {
    public int[] findErrorNums(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        int total = n*(n+1)/2;

        int sum = nums[0];
        int dup=-1;

        for(int i = 1; i <n; i++){
            if(nums [i] == nums[i-1]){
                dup = nums[i];
            }

            sum+= nums[i];
        }

        int missing = total - (sum - dup);

        int ans[] = {dup,missing};


        return ans;
    }
}