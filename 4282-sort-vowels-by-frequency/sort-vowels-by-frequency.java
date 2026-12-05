class Solution {
    public String sortVowels(String s) {
        Map<Character, Integer> map = new HashMap<>();
        List<Character> ls = new ArrayList<>();

        for(char ch : s.toCharArray()){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch =='o' || ch == 'u'){
                map.put(ch, map.getOrDefault(ch, 0) + 1);
                if(!ls.contains(ch)) ls.add(ch);
            }
            
        }

        ls.sort((a, b) -> map.get(b) - map.get(a));

        //final traversal
        StringBuilder sb = new StringBuilder();

        int i = 0;
        int counter = 0;

        for(char ch : s.toCharArray()){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch =='o' || ch == 'u'){
                char vow = ls.get(i);
                counter++;

                if(counter == map.get(ls.get(i))){
                    counter = 0;
                    i++;
                }

                sb.append(vow);
            }else{
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}