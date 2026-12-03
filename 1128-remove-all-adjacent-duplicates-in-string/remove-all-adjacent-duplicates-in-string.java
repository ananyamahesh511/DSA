class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty() && st.peek() == ch){
                st.pop();
                continue;
            }else{
                st.push(ch);
            }
        }

        List<Character> ls = new ArrayList<>();

        while(!st.isEmpty()){
            ls.add(0, st.pop());
        }

        char[] res = new char[ls.size()];
        for (int i = 0; i < ls.size(); i++) {
            res[i] = ls.get(i);
        }

        return new String(res);
    }
}