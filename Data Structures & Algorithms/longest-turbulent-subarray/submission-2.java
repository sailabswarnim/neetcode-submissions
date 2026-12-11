class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int l = 0;
        int maxLen = 1;
        int prevSign = 0;

        for(int r = 1; r < arr.length; r++){
            int currSign = Integer.compare(arr[r-1], arr[r]);

            if(currSign == 0){
                l = r;
            } else if (currSign == prevSign){
                l = r - 1;
            }

            maxLen = Math.max(maxLen, r - l + 1);
            prevSign = currSign;
        }

        return maxLen;
    }
}