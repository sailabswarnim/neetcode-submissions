class Solution {
    public int openLock(String[] deadends, String target) {
        int res = 0;
        Queue<Pair> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        HashSet<String> deads = new HashSet<>();

        for(String dEnd : deadends){
            deads.add(dEnd);
        }

        if(deads.contains("0000")){
            return -1;
        }

        queue.add(new Pair("0000", 0));

        while(!queue.isEmpty()){
            Pair p = queue.poll();
            String str = p.s;
            if(visited.contains(str)){
                continue;
            }

            if(deads.contains(str)){
                continue;
            }

            if(str.equals(target)){
                return p.level;
            }

            for(int i = 0; i < 4; i++){
                Character c = str.charAt(i);
                int digit = c - '0';

                // add up
                int up = (digit + 1) % 10;
                c = (char) (up + '0');
                char[] charArr = str.toCharArray();
                charArr[i] = c;
                String upStr = new String(charArr);
                queue.add(new Pair(upStr, p.level + 1));

                // add down
                int down = (digit - 1 + 10) % 10;
                c = (char) (down + '0');
                charArr = str.toCharArray();
                charArr[i] = c;
                String downStr = new String(charArr);
                queue.add(new Pair(downStr, p.level + 1));
            }

            visited.add(str);
        } 

        return -1;
    }

    public class Pair {
        String s;
        int level;

        Pair(String s, int level){
            this.s = s;
            this.level = level;
        }
    }
}