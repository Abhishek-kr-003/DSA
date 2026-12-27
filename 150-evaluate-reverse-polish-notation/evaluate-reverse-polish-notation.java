class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i = 0 ; i < tokens.length ; i++){

            String ch = tokens[i];
            if(ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/")){
                int y = stack.pop(); //Remember that the first operand popped is right hand and second one is left 
                int x = stack.pop();
                
                int res = 0;
                if(ch.equals("+"))res = x + y;
                if(ch.equals("-"))res = x - y;
                if(ch.equals("*"))res = x * y;
                if(ch.equals("/"))res = x / y;

                stack.push(res);
                
            }
            else{
                stack.push(Integer.valueOf(ch));
            }
        }
        return stack.pop();
    }
}