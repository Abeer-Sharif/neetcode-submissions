class Solution {
    List<List<Integer>> res = new ArrayList<>() ;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        dfs( nums, target,  0, new ArrayList<>());
        return res;
    }
    private void dfs(int[] nums, int target,int i, List<Integer>cur){
        //target - nums[i]: subtract the selected number from the remaining target.
        if ( target == 0){
            res.add(new ArrayList<>(cur));
            return;
        }
        if ( i >= nums.length || target < 0) return;
        cur.add(nums[i]);
        dfs(nums, target - nums[i], i, cur);
        cur.removeLast();
        dfs(nums, target, i+1, cur);
        //explore the second possibility: don't select the current number.
    }

}
