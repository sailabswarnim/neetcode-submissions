class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        DSU uf = new DSU(n);
        HashMap<String, Integer> emailToIdx = new HashMap<>();
        HashMap<Integer, List<String>> idxToEmail = new HashMap<>();

        for(int i = 0; i < n; i++){
            List<String> account = accounts.get(i);

            for(int j = 1; j < account.size(); j++){
                String email = account.get(j);
                if(emailToIdx.containsKey(email)){
                    uf.union(i, emailToIdx.get(email));
                } else {
                    emailToIdx.put(email, i);
                }
            }
        }

        for(String email : emailToIdx.keySet()){
            int idx = uf.find(emailToIdx.get(email));

            idxToEmail.putIfAbsent(idx, new ArrayList<>());
            idxToEmail.get(idx).add(email);
        }

        List<List<String>> result = new ArrayList<>();

        for(Integer idx : idxToEmail.keySet()){
            String name = accounts.get(idx).get(0);

            List<String> curr = new ArrayList<>();
            curr.add(name);

            for(String email : idxToEmail.get(idx)){
                curr.add(email);
            }

            result.add(curr);
        }

        return result;
    }

    public class DSU {
        int[] parent;
        int[] rank;

        DSU(int n){
            parent = new int[n];
            rank = new int[n];

            for(int i = 0; i < n; i++){
                parent[i] = i;
            }

            for(int i = 0; i < n; i++){
                rank[i] = 1;
            }
        }

        public int find(int x){
            if(parent[x] != x){
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        public void union(int x, int y){
            int parentX = find(x);
            int parentY = find(y);

            if(parentX == parentY){
                return;
            }

            if(rank[parentX] > rank[parentY]){
                parent[parentY] = parentX;
                rank[parentX]++;
            } else {
                parent[parentX] = parentY;
                rank[parentY]++;
            }
        }
    }
}