class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>(); // Create a hashmap called res
        
        for (String s : strs) { //Iterate thought the given elements 
            char[] charArray = s.toCharArray(); //
            Arrays.sort(charArray);
            String sortedS = new String(charArray);
            
            if (!res.containsKey(sortedS)) {
                res.put(sortedS, new ArrayList<>());
            }
            res.get(sortedS).add(s);
        }
        
        return new ArrayList<>(res.values());
    }
}
