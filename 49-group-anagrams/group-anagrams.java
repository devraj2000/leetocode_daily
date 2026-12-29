// Traverse the string array, sort each string in character group order to get a new string.
// Use the new string as key and as value, and store them in the hash table 
// When we find the same key agian in traversal, add it to the  value.


class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            char[] chars = str.toCharArray();

     
            Arrays.sort(chars);

            String key = new String(chars);

      
            map.computeIfAbsent(key, k -> new ArrayList<>())
               .add(str);
        }

        return new ArrayList<>(map.values());
    }
}
  