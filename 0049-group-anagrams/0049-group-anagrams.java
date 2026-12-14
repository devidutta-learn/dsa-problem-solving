class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String> > map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {

            char[] arr = strs[i].toCharArray(); 
            Arrays.sort(arr);
            String key = new String(arr);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(strs[i]);
        }

        return new ArrayList<>(map.values());

    }
}