class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0;
        int currSum = 0;
        int minWindowLen = Integer.MAX_VALUE;
        while(right < nums.length){
            currSum += nums[right];
            if(currSum >= target){
                while(left <= right && currSum >= target){
                    minWindowLen = Math.min(minWindowLen, right - left + 1);
                    currSum -= nums[left];
                    left++;
                }
            }
            right++;
        }

        return (minWindowLen == Integer.MAX_VALUE) ? 0 : minWindowLen;
    }
}