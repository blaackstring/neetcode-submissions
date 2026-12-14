class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
             List<List<String>> result = new ArrayList<>();
          int n = strs.length;
        boolean[] used = new boolean[n];
      for (int i = 0; i < n; i++) {
            if (used[i]) continue; // अगर पहले से ग्रुप हो चुका है
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            used[i] = true;
            
            Map<Character, Integer> freqMap1 = getFrequencyMap(strs[i]);
            
            for (int j = i + 1; j < n; j++) {
                if (used[j]) continue;
                Map<Character, Integer> freqMap2 = getFrequencyMap(strs[j]);
                
                if (freqMap1.equals(freqMap2)) {
                    group.add(strs[j]);
                    used[j] = true;
                }
            }
            result.add(group);
        }
        
        return result;
    }

    private static Map<Character, Integer> getFrequencyMap(String str) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        return map;
    }
}
