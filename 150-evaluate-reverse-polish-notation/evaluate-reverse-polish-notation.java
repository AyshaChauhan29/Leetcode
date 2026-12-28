class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        int res = 0;

        for(int i=0; i<tokens.length; i++){
            String c = tokens[i];

            if(!c.equals("+") && !c.equals("-") && !c.equals("*") && !c.equals("/")){
                s.push(Integer.parseInt(c));
            }
            else{
                int a = s.pop();
                int b = s.pop();

                if(c.equals("+")) res = b+a;
                if(c.equals("-")) res = b-a;
                if(c.equals("*")) res = b*a;
                if(c.equals("/")) res = b/a;

                s.push(res);
            }
        }
        return s.peek();
    }
}