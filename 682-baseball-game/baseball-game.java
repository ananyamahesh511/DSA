class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int sum = 0;

        for(int i=0; i<operations.length; i++){
            String s = operations[i];

            if(s.equals("D")){
                st.push(2*st.peek());
            }else if(s.equals("C")){
                st.pop();
            }else if(s.equals("+")){
                int n1 = st.pop();
                int n2 = st.pop();
                st.push(n2);            // restore second element first
                st.push(n1);            // restore top element second
                st.push(n1 + n2);
            }else{
                st.push(Integer.parseInt(s));
            }
        }

        while(!st.isEmpty()){
            sum += st.pop();
        }

        return sum;
    }
}