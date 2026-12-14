class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map <String,List<String>> res=new HashMap<>();
        for(String word: strs){
            int []count=new int [26];

            for(int i=0;i<word.length();i++){
                count[word.charAt(i)-'a']++;
            }

            StringBuilder sb=new StringBuilder();
            for(int c:count){
                sb.append('#').append(c);
            }

            String key=sb.toString();
            res.computeIfAbsent(key,k->new ArrayList<>()).add(word);

        }
        return new ArrayList<>(res.values());
    }
}