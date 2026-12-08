class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> strsMap = new HashMap<>();
        for(String s:strs) {
            int[] count = new int[26];
            for (char c:s.toCharArray()) {
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            strsMap.putIfAbsent(key, new ArrayList<>());
            strsMap.get(key).add(s);
        }
        return new ArrayList<>(strsMap.values());
    }
}
