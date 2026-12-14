class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);
        boolean[] chosen = new boolean[nums.length];

        permuteUniqueRec(nums, curr, chosen);
        return res;
    }

    public void permuteUniqueRec(int[] nums, List<Integer> curr, boolean[] chosen){
        if(curr.size() == nums.length){
            res.add(new ArrayList<>(curr));
        }

        for(int i = 0; i < nums.length; i++){
            if(!chosen[i]){
                if(i > 0 && (nums[i] == nums[i-1]) && !chosen[i-1]){
                    continue;
                }

                chosen[i] = true;
                curr.add(nums[i]);

                permuteUniqueRec(nums, curr, chosen);

                curr.remove(curr.size() - 1);
                chosen[i] = false;
            }
        }

        return;
    }
}