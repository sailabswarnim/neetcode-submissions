class Solution {
    // backTrack
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }

        if(sum % k != 0){
            return false;
        }

        int[] partitions = new int[k];
        return backTrack(nums, k, 0, sum / k, partitions);
    }

    boolean backTrack(int[] nums, int k, int start, int target, int[] partitions){
        if(start == nums.length){
            for(int i = 0; i < k; i++){
                if(partitions[i] != target){
                    return false;
                }
            }

            return true;
        }

        boolean result = false;
        for(int i = 0; i < k; i++){
            if(partitions[i] + nums[start] > target){
                continue;
            }

            if(i > 0 && partitions[i] == partitions[i-1]){
                continue;
            }

            partitions[i] += nums[start];
            result |= backTrack(nums, k, start + 1, target, partitions);
            if(result){
                return true;
            }
            partitions[i] -= nums[start];
        }

        return result;
    }
}