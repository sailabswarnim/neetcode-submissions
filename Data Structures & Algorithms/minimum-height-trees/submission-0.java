class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        int[] state = new int[n];

        for(int i = 0; i < n; i++){
            graph.putIfAbsent(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            int a = edge[0];
            int b = edge[1];

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        HashMap<Integer, List<Integer>> heightToNode = new HashMap<>();
        int minHeight = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            Arrays.fill(state, 0);

            int height = dfs(graph, i, state);
            minHeight = Math.min(minHeight, height);
            heightToNode.putIfAbsent(height, new ArrayList<>());
            heightToNode.get(height).add(i);
        }

        return heightToNode.get(minHeight);

    }


    public int dfs(HashMap<Integer, List<Integer>> graph, int node, int[] state){
        if(state[node] == 2){
            return 0;
        }

        state[node] = 1;
        int height = Integer.MIN_VALUE;

        for(int nbr : graph.get(node)){
            if(state[nbr] == 0){
                height = Math.max(height, 1 + dfs(graph, nbr, state));
            }
        }

        state[node] = 2;
        return height;
    }
}