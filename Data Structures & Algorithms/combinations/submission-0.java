class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        combineRec(n,k,new ArrayList<>(), 1);

        return res;
    }

    public void combineRec(int n, int k, List<Integer> curr, int start) {
        if(curr.size() == k){
            res.add(new ArrayList<>(curr));
            return;
        }

        
        for(int i = start; i <= n; i++){
            curr.add(i);
            combineRec(n, k, curr, i + 1);
            curr.remove(curr.size()-1);
        }

        return;
    }
}