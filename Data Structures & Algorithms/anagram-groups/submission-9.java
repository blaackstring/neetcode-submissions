class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //sorts the strs[i] then lookup in map ,map will be strng ,list type\

        Map<String,List<String>> map = new HashMap<>();


         for(int i=0;i<strs.length;i++)
         {  
            char [] c = strs[i].toCharArray();

            Arrays.sort(c);

            String s = new String(c);

            if(map.containsKey(s))
            {

              List<String> list = map.get(s);
              list.add(strs[i]);
              map.put(s,list);
            }
          else{  List<String> list= new ArrayList<>();
            list.add(strs[i]);
            map.put(s,list);
          }
          
         }
          List<List<String>> list = new ArrayList<>();
            for(List<String> value:map.values())
            {
             list.add(value);
            }
         return list;
    }
}
