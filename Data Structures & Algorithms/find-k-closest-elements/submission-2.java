class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair> heap = new PriorityQueue<>((a,b) -> (a.diff != b.diff ) ?b.diff - a.diff : b.num - a.num);

        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < k; i++){
            heap.add(new Pair(arr[i], x));
        }

        for(int i = k; i < arr.length; i++){
            if(Math.abs(x-arr[i]) > heap.peek().diff){
                break;
            }
            else if (Math.abs(x-arr[i]) == heap.peek().diff){
                if(heap.peek().num > arr[i]){
                    break;
                }
            } else {
                heap.poll();
                heap.add(new Pair(arr[i], x));
            }
        }

        while(!heap.isEmpty()){
            result.add(heap.poll().num);
        }

        Collections.sort(result);
        return result;
    }

    public class Pair {
        int num;
        int diff;

        Pair(int num, int target){
            this.num = num;
            this.diff = Math.abs(target - num);
        }
    }
}