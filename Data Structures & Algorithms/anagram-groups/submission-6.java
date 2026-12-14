class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //      List<List<String>> result = new ArrayList<>();
        //   int n = strs.length;
    //     boolean[] used = new boolean[n];
    //   for (int i = 0; i < n; i++) {
    //         if (used[i]) continue;
    //         List<String> group = new ArrayList<>();
    //         group.add(strs[i]);
    //         used[i] = true;
            
    //         Map<Character, Integer> freqMap1 = getFrequencyMap(strs[i]); //O(N)
            
    //         for (int j = i + 1; j < n; j++) {
    //             if (used[j]) continue;
    //             Map<Character, Integer> freqMap2 = getFrequencyMap(strs[j]);//O(N)
                
    //             if (freqMap1.equals(freqMap2)) {
    //                 group.add(strs[j]);
    //                 used[j] = true;
    //             }
    //         }
    //         result.add(group);
    //     }
        
    //     return result;
    // }

    // private static Map<Character, Integer> getFrequencyMap(String str) {
    //     Map<Character, Integer> map = new HashMap<>();
    //     for (char c : str.toCharArray()) {
    //         map.put(c, map.getOrDefault(c, 0) + 1);
    //     }
    //     return map;

    List<List<String>> result = new ArrayList<>();
    int n = strs.length;
    HashMap<String,List<String>> map=new HashMap<>();

  //charter wise sort kiya then usee hee key bana liya
  // kyoki multiple words cat,tac,act ka same key act hee hoga

  //then iterate kiya map pr ,current string ko sort kiya 
  // then usse string  ke base pr searcch kiya agar result aaya to add kiya
  // then removekiya map se ki dubara vo naa aia
    for(int i=0;i<n;i++)
    {
        char[] c_arr=strs[i].toCharArray();
        Arrays.sort(c_arr);
        String key = new String(c_arr); // "act"

        if(map.containsKey(key)) {
                List<String> v = map.get(key);
                v.add(strs[i]); // update
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                map.put(key, list);
            }
    }
    
          
    for(int i=0;i<n;i++)
    {
        char[] c_arr=strs[i].toCharArray();
        Arrays.sort(c_arr);
        String key = new String(c_arr); // "act"

        if(map.containsKey(key))
        {
            result.add(map.get(key));
            map.remove(key);
        }
    }


  return result;
    }
}
