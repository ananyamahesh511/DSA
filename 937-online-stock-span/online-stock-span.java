class Pair{
    int price;
    int span;

    public Pair(int price, int span){
        this.price = price;
        this.span = span;
    }
}

class StockSpanner {
    Stack<Pair> st;
    int index = 0;

    public StockSpanner() {
        st = new Stack<>();
    }
    
    public int next(int price) {
        int ans = 1;

        while(!st.isEmpty() && st.peek().price <= price){
            ans += st.pop().span;
        }

        st.push(new Pair(price, ans));

        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */