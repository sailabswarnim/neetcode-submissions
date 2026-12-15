// Two Stacks
class FreqStack {
    HashMap<Integer, Stack<Integer>> stacks;
    HashMap<Integer, Integer> freqMap;
    int maxCount;
    public FreqStack() {
        stacks = new HashMap<>();
        freqMap = new HashMap<>();
        maxCount = 0;
    }
    
    public void push(int val) {
        int freq = 1;
        if(freqMap.containsKey(val)){
            freq = freqMap.get(val) + 1;
        }
        freqMap.put(val, freq);
        maxCount = Math.max(maxCount, freq);
        stacks.putIfAbsent(freq, new Stack<>());
        stacks.get(freq).push(val);
    }
    
    public int pop() {
        int res = stacks.get(maxCount).pop();
        freqMap.put(res, freqMap.get(res) - 1);
        if(stacks.get(maxCount).isEmpty()){
            maxCount--;
        }

        return res;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */