class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int []ans = new int [nums.length];


        for(int i = 0; i<n; i++){            
            for(int j = 0; j<n; j++){

                if(i != j){
                    if(nums[i] > nums[j]){
                        ans[i]++;
                    }
                }

            }

        }

        return ans;

        
        
    }
}