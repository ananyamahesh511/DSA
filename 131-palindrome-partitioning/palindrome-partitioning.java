class Solution {
    boolean isPal(String s){
        int n = s.length();

        for(int i=0; i<n/2; i++){
            if(s.charAt(i) != s.charAt(n-i-1)){
                return false;
            }
        }

        return true;
    }

    void util(String s, List<List<String>> res, List<String> ls){
        if(s == ""){
            res.add(new ArrayList<>(ls));
            return;
        }

        for(int i=0; i<s.length(); i++){
            if(isPal(s.substring(0, i+1))){
                ls.add(s.substring(0, i+1));

                util(s.substring(i+1), res, ls);

                ls.remove(ls.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        List<List<String>>  res = new ArrayList<>();
        List<String> ls = new ArrayList<>();

        util(s, res, ls);

        return res;
    }
}