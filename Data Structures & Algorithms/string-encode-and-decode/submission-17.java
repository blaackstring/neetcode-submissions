class Solution {

    public String encode(List<String> strs) {
  StringBuilder sb = new StringBuilder();
     for(int i =0 ;i<strs.size();i++)
     {
        String s = strs.get(i);
         int l = s.length();
        
        sb.append(l+"#"+s);

     }

     return sb.toString();
     
    }

    public List<String> decode(String str) {

 List<String> s = new ArrayList<>();
 int i = 0;
 int j = 0;
 int length = str.length();

   while(i<length && j<length)
   {
       if(str.charAt(j)=='#')
       {
        String totalLengthString = str.substring(i,j);

        int lengthOfString = Integer.parseInt(totalLengthString);

        s.add(str.substring(j+1, j+1+lengthOfString));
        
        j = j + 1 + lengthOfString;
        i = j;

       }
       else j++;
   }
   return s;
}
}