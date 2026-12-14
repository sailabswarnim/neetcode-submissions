class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(Character c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> b.count - a.count);

        for(Character c : map.keySet()){
            Pair p = new Pair(c, map.get(c));

            pq.add(p);
        }

        StringBuilder res = new StringBuilder();

        while(!pq.isEmpty()){
            Pair pair = pq.poll();

            Character character = pair.c;
            int count = pair.count;

            if(res.length() == 0 || res.charAt(res.length()-1) != character){
                res.append(character);
                count--;

                if(count != 0){
                    pair.count = count;
                    pq.add(pair);
                }
            } else {
                if(pq.isEmpty()){
                    return "";
                } else {
                    Pair nextP = pq.poll();
                    res.append(nextP.c);

                    if(nextP.count > 1){
                       nextP.count = nextP.count - 1;
                       pq.add(nextP);
                    }
                    pq.add(pair);
                }
            }
        }

        return res.toString();
    }

    public class Pair {
        int count;
        Character c;

        Pair(Character c, int count){
            this.count = count;
            this.c = c;
        }
    }
}