class Solution {
    // Binary search
    
    public int shipWithinDays(int[] weights, int days) {
        int minCap = Integer.MIN_VALUE;
        int maxCap = 0;
        for(int weight : weights){
            minCap = Math.max(minCap, weight);
            maxCap += weight;
        }

        int l = minCap;
        int r = maxCap;
        int minCapacity = Integer.MAX_VALUE;
        while(l <= r){
            int mid = l + (r-l)/2;
            if(validCapacity(weights, mid, days)){
                minCapacity = Math.min(minCapacity, mid);
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return minCapacity;
    }

    public boolean validCapacity(int[] weights, int cap, int days){
        int daysCompleted = 0;
        int i = 0;
        while(i < weights.length){
            daysCompleted++;
            int currWeight = 0;
            while(i < weights.length && currWeight + weights[i] <= cap){
                currWeight += weights[i];
                i++;
            }
        }

        return daysCompleted <= days;
    }
}