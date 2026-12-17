class Solution {
    // Top Sort
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n == 1){
            return new ArrayList<>(List.of(0));
        }

        if(n == 2){
            return new ArrayList<>(List.of(0,1));
        }

        HashMap<Integer, Integer> inDegrees = new HashMap<>();
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        Queue<Integer> leaves = new LinkedList<>();
        for(int i = 0; i < n; i++){
            graph.putIfAbsent(i, new ArrayList<>());
            inDegrees.putIfAbsent(i, 0);
        }

        for(int[] edge : edges){
            int a = edge[0];
            int b = edge[1];

            graph.get(a).add(b);
            inDegrees.put(b, inDegrees.get(b) + 1);

            graph.get(b).add(a);
            inDegrees.put(a, inDegrees.get(a) + 1);
        }

        for(int possibleLeaf : inDegrees.keySet()){
            if(inDegrees.get(possibleLeaf) == 1){
                leaves.add(possibleLeaf);
            }
        }

        while(!leaves.isEmpty()){
            if(n <= 2) return new ArrayList<>(leaves);
            int size = leaves.size();
            for(int i = 0; i < size; i++){
                int leaf = leaves.poll();
                n--;

                for(int nbr : graph.get(leaf)){
                    inDegrees.put(nbr, inDegrees.get(nbr) - 1);

                    if(inDegrees.get(nbr) == 1){
                        leaves.add(nbr);
                    }
                }
            }
        }

        return new ArrayList<>();
    }
}