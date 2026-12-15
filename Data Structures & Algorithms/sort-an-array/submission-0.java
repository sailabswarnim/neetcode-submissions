class Solution {
    public int[] sortArray(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    public int[] mergeSort(int[] nums, int start, int end){
        if(start < 0 || start >= nums.length || end < 0 || end >= nums.length || start > end){
            return new int[0];
        }

        if(start == end){
            return new int[]{nums[start]};
        }

        int mid = start + (end - start)/2;

        int[] first = mergeSort(nums, start, mid);
        int[] second = mergeSort(nums, mid + 1, end);

        int[] result = new int[first.length + second.length];

        int i = 0, j = 0, k = 0;
        while(i < first.length && j < second.length){
            if(first[i] < second[j]){
                result[k] = first[i];
                i++;
            } else {
                result[k] = second[j];
                j++;
            }
            k++;
        }

        while(i < first.length){
            result[k] = first[i];
            i++;
            k++;
        }

        while(j < second.length){
            result[k] = second[j];
            j++;
            k++;
        }

        return result;
    }
}