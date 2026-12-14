class Solution {
    public String longestCommonPrefix(String[] strs) {
      String s=strs[0]; //dance
      if(s.length()==1) return s;
    
        for(int i=0;i<strs.length;i++)
        {    String ss=strs[i]; //dag
             if(ss.length()==0) return "";

               int minLen=Math.min(s.length(),ss.length());
               String t="";
               for(int j=0;j<minLen;j++)
               {      
                      if(ss.charAt(j)==s.charAt(j)) {
                        t+=ss.charAt(j);
                      }
                    else break;
                      
                       
                      
                    
               }
               s=t;
               
        }

        return s;
    }
}