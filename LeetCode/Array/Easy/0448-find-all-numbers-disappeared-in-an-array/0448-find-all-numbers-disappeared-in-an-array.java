class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        int n = nums.length;
        int []hash = new int[nums.length+1];

        for(int i = 0; i<n; i++){
            hash[nums[i]] = 1;
        }

        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i<n+1; i++){
            if(hash[i] == 0){
                ans.add(i);
            }
        }
        return ans;
    }
}