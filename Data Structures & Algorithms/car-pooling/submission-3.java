class Solution {
    // Heap Sol
    public boolean carPooling(int[][] trips, int capacity) {
        PriorityQueue<int[]> heapEnd = new PriorityQueue<>((a,b) -> a[2] - b[2]);
        PriorityQueue<int[]> heapStart = new PriorityQueue<>((a,b) -> a[1] - b[1]);

        for(int[] trip : trips){
            heapEnd.add(trip);
            heapStart.add(trip);
        }

        int runningLoad = 0;
        while(!heapStart.isEmpty()){
            int[] currTrip = heapStart.poll();
            int currStart = currTrip[1];
            int incomingLoad = currTrip[0];
            int currEnd = currTrip[2];

            while(!heapEnd.isEmpty() && heapEnd.peek()[2] <= currStart){
                runningLoad -= heapEnd.poll()[0];
            }

            runningLoad += incomingLoad;

            if(runningLoad > capacity){
                return false;
            }

        }

        return true;
    }
}