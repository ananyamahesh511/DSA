class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<tokens.length; i++){
            String str = tokens[i];

            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")){
                int op2 = st.pop();

                int op1 = st.pop();

                int res = 0;

                if(str.equals("+")){
                    res = op1 + op2;
                }else if(str.equals("-")){
                    res = op1 - op2;
                }else if(str.equals("*")){
                    res = op1 * op2;
                }else{
                    res = op1 / op2;
                }

                st.push(res);
            }else{
                int val = Integer.parseInt(str+"");
                st.push(val);
            }
        }

        return st.peek();
    }
}