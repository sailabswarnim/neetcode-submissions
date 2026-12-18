class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for(int a : asteroids){
            if(stack.isEmpty() || a > 0 || stack.peek() < 0){
                stack.push(a);
            } else {
                if(stack.peek() > Math.abs(a)){
                    continue;
                } else {
                    while(!stack.isEmpty() &&  stack.peek() > 0 && Math.abs(a) > stack.peek()){
                        stack.pop();
                    }


                    if(stack.isEmpty() || stack.peek() < 0){
                        stack.push(a);
                    }

                    if(Math.abs(a) == stack.peek()){
                        stack.pop();
                        continue;
                    }
                }
            }
        }

        int[] result = new int[stack.size()];

        for(int i = 0; i < result.length; i++){
            result[result.length - i - 1] = stack.pop();
        }

        return result;
    }
}