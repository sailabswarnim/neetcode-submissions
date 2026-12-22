class Solution {
    // BackTrack
    public boolean makesquare(int[] matchsticks) {
        int perimeter = 0;
        for(int match : matchsticks){
            perimeter += match;
        }

        if(perimeter % 4 != 0){
            return false;
        }

        int[] sides = new int[4];
        return makesquare(matchsticks, sides, perimeter / 4, 0);
    }

    public boolean makesquare(int[] matchsticks, int[] sides, int sideLength, int start){
        if(start == matchsticks.length){
            for(int i = 0; i < 4; i++){
                if(sides[i] != sideLength){
                    return false;
                }
            }

            return true;
        }

        boolean result = false;
        for(int j = 0; j < 4; j++){
                if(sides[j] + matchsticks[start] > sideLength){
                    continue ;
                }

                if(j >0 && sides[j] == sides[j-1]){
                    continue;
                }

                sides[j] += matchsticks[start];
                result |= makesquare(matchsticks, sides, sideLength, start + 1);
                if(result){
                    return true;
                }

                sides[j] -= matchsticks[start];
                
            }

        return result;
    }
}
